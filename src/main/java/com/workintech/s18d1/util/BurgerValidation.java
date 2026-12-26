package com.workintech.s18d1.util;

import com.workintech.s18d1.entity.Burger;
import com.workintech.s18d1.exceptions.BurgerException;
import org.springframework.http.HttpStatus;

public class BurgerValidation {

    private BurgerValidation() {
    }

    public static void checkBurger(Burger burger) {
        if (burger.getName() == null || burger.getName().isBlank()) {
            throw new BurgerException("Burger name cannot be empty", HttpStatus.BAD_REQUEST);
        }
        if (burger.getPrice() != null && burger.getPrice() < 0) {
            throw new BurgerException("Burger price cannot be negative", HttpStatus.BAD_REQUEST);
        }
    }

    public static void checkId(Long id) {
        if (id == null || id <= 0) {
            throw new BurgerException("Id must be greater than zero: " + id, HttpStatus.BAD_REQUEST);
        }
    }
}
