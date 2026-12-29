package defpackage;

import java.util.Calendar;
import java.util.Locale;
public abstract class gkh {
    public static int a(int i) {
        if (i < 100 && i >= 0) {
            if (fm5.I == null) {
                fm5.I = new fm5((byte) 16);
            }
            return Integer.parseInt(String.format(Locale.US, "%s%02d", eu2.n(2, 0, String.valueOf(Calendar.getInstance().get(1))), Integer.valueOf(i)));
        }
        return i;
    }
}
