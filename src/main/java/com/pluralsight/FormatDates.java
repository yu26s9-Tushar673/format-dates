package com.pluralsight;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class FormatDates
{
    static void main() {
        LocalDateTime today = LocalDateTime.now();

        DateTimeFormatter format1 = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        DateTimeFormatter format2 = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        DateTimeFormatter format3 = DateTimeFormatter.ofPattern("EEEE dd, yyyy");
        DateTimeFormatter format4 = DateTimeFormatter.ofPattern("EEEE, MMM dd, yyyy HH:mm");
        DateTimeFormatter format5 = DateTimeFormatter.ofPattern("HH:mm 'on' dd-MMM-yyyy");

        String formattedDate1 = today.format(format1);
        String formattedDate2 = today.format(format2);
        String formattedDate3 = today.format(format3);
        String formattedDate4 = today.format(format4);
        String formattedDate5 = today.format(format5);

        System.out.println(formattedDate1);
        System.out.println(formattedDate2);
        System.out.println(formattedDate3);
        System.out.println(formattedDate4);
        System.out.println(formattedDate5);
    }
}
