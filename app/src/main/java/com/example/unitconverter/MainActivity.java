package com.example.unitconverter;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import java.util.*;

public class MainActivity extends AppCompatActivity {

    EditText inputValue;
    Spinner categorySpinner, fromUnitSpinner, toUnitSpinner;
    Button convertButton;
    TextView resultText;

    Map<String, String[]> unitMap = new HashMap<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputValue = findViewById(R.id.inputValue);
        categorySpinner = findViewById(R.id.categorySpinner);
        fromUnitSpinner = findViewById(R.id.fromUnitSpinner);
        toUnitSpinner = findViewById(R.id.toUnitSpinner);
        convertButton = findViewById(R.id.convertButton);
        resultText = findViewById(R.id.resultText);

        // Step 1: Categories and Units
        String[] categories = {"Length", "Weight", "Distance", "Temperature", "Time"};
        unitMap.put("Length", new String[]{"Centimeter", "Meter"});
        unitMap.put("Weight", new String[]{"Gram", "Kilogram"});
        unitMap.put("Distance", new String[]{"Meter", "Kilometer"});
        unitMap.put("Temperature", new String[]{"Celsius", "Fahrenheit"});
        unitMap.put("Time", new String[]{"Seconds", "Minutes"});

        ArrayAdapter<String> categoryAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, categories);
        categorySpinner.setAdapter(categoryAdapter);

        // Step 2: Update unit spinners on category change
        categorySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selectedCategory = categories[position];
                String[] units = unitMap.get(selectedCategory);

                ArrayAdapter<String> unitAdapter = new ArrayAdapter<>(MainActivity.this, android.R.layout.simple_spinner_dropdown_item, units);
                fromUnitSpinner.setAdapter(unitAdapter);
                toUnitSpinner.setAdapter(unitAdapter);
            }
            @Override public void onNothingSelected(AdapterView<?> parent) {}
        });

        // Step 3: Convert logic
        convertButton.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                String category = categorySpinner.getSelectedItem().toString();
                String fromUnit = fromUnitSpinner.getSelectedItem().toString();
                String toUnit = toUnitSpinner.getSelectedItem().toString();
                String input = inputValue.getText().toString();

                if (input.isEmpty()) {
                    resultText.setText("Please enter a value.");
                    return;
                }

                double value = Double.parseDouble(input);
                double result = convertValue(category, fromUnit, toUnit, value);
                resultText.setText(value + " " + fromUnit + " = " + result + " " + toUnit);
            }
        });
    }

    private double convertValue(String category, String from, String to, double value) {
        switch (category) {
            case "Length":
                if (from.equals("Centimeter") && to.equals("Meter")) return value / 100;
                if (from.equals("Meter") && to.equals("Centimeter")) return value * 100;
                break;
            case "Weight":
                if (from.equals("Gram") && to.equals("Kilogram")) return value / 1000;
                if (from.equals("Kilogram") && to.equals("Gram")) return value * 1000;
                break;
            case "Distance":
                if (from.equals("Meter") && to.equals("Kilometer")) return value / 1000;
                if (from.equals("Kilometer") && to.equals("Meter")) return value * 1000;
                break;
            case "Temperature":
                if (from.equals("Celsius") && to.equals("Fahrenheit")) return (value * 9 / 5) + 32;
                if (from.equals("Fahrenheit") && to.equals("Celsius")) return (value - 32) * 5 / 9;
                break;
            case "Time":
                if (from.equals("Seconds") && to.equals("Minutes")) return value / 60;
                if (from.equals("Minutes") && to.equals("Seconds")) return value * 60;
                break;
        }
        return value;
    }
}