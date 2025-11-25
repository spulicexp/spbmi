package com.tericcabrel.bmi.dtos;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

public class UserInfoDto {
    @Min(value = 2, message = "The code must be equal or greater than 3")
    @Max(value = 800, message = "The code must be equal or lower than 800")
    private double weight;

    @Min(value = 40, message = "The code must be equal or greater than 40")
    @Max(value = 300, message = "The code must be equal or lower than 300")
    private double height;

    public UserInfoDto setWeight(double weight) {
        this.weight = weight;
        return this;
    }

    public UserInfoDto setHeight(double height) {
        this.height = height;
        return this;
    }

    public double getWeight() {
        return this.weight;
    }

    public double getHeight() {
        return this.height;
    }

    public double getComputedHeight() {
        return this.height / 100;
    }
}
