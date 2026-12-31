package defpackage;

import java.util.Calendar;
import java.util.Locale;
public abstract class tsh {
    public static int a(int i) {
        if (i < 100 && i >= 0) {
            if (bj5.I == null) {
                bj5.I = new bj5((byte) 16);
            }
            return Integer.parseInt(String.format(Locale.US, "%s%02d", os2.n(2, 0, String.valueOf(Calendar.getInstance().get(1))), Integer.valueOf(i)));
        }
        return i;
    }
}
