package defpackage;

import java.util.Calendar;
import java.util.Locale;
public abstract class e5f {
    public static int a(int i) {
        if (i < 100 && i >= 0) {
            if (f6g.I == null) {
                f6g.I = new f6g((byte) 15);
            }
            return Integer.parseInt(String.format(Locale.US, "%s%02d", yw2.n(2, 0, String.valueOf(Calendar.getInstance().get(1))), Integer.valueOf(i)));
        }
        return i;
    }
}
