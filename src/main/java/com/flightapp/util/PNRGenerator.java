package com.flightapp.util;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class PNRGenerator {
    
    private static final String CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final SecureRandom random = new SecureRandom();
    
    /**
     * Generates a unique PNR (Passenger Name Record)
     * Format: XXYYDDD (XX = random letters, YY = year, DDD = day of year + random)
     */
    public static String generatePNR() {
        StringBuilder pnr = new StringBuilder();
        
        // Add 2 random letters
        for (int i = 0; i < 2; i++) {
            pnr.append(CHARACTERS.charAt(random.nextInt(26)));
        }
        
        // Add year (last 2 digits)
        LocalDateTime now = LocalDateTime.now();
        pnr.append(now.format(DateTimeFormatter.ofPattern("yy")));
        
        // Add day of year + random 3 digits
        int dayOfYear = now.getDayOfYear();
        pnr.append(String.format("%03d", dayOfYear % 1000));
        
        // Add 3 random alphanumeric characters
        for (int i = 0; i < 3; i++) {
            pnr.append(CHARACTERS.charAt(random.nextInt(CHARACTERS.length())));
        }
        
        return pnr.toString();
    }
    
    /**
     * Validates PNR format
     */
    public static boolean isValidPNR(String pnr) {
        if (pnr == null || pnr.length() != 10) {
            return false;
        }
        return pnr.matches("^[A-Z0-9]{10}$");
    }
}
