package defpackage;

import android.os.Bundle;
public abstract class s79 {
    public static final String a;

    static {
        String str = pjf.a;
        a = "0";
    }

    public static s79 a(Bundle bundle) {
        String str = a;
        int i = bundle.getInt(str, -1);
        boolean z = false;
        boolean z2 = true;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        String str2 = fye.d;
                        if (bundle.getInt(str, -1) != 3) {
                            z2 = false;
                        }
                        a7i.f(z2);
                        if (bundle.getBoolean(fye.d, false)) {
                            return new fye(bundle.getBoolean(fye.e, false));
                        }
                        return new fye();
                    }
                    qf6.j(loa.k(i, "Unknown RatingType: "));
                    return null;
                }
                String str3 = hya.d;
                if (bundle.getInt(str, -1) == 2) {
                    z = true;
                }
                a7i.f(z);
                int i2 = bundle.getInt(hya.d, 5);
                float f = bundle.getFloat(hya.e, -1.0f);
                if (f == -1.0f) {
                    return new hya(i2);
                }
                return new hya(i2, f);
            }
            String str4 = dc8.c;
            if (bundle.getInt(str, -1) == 1) {
                z = true;
            }
            a7i.f(z);
            float f2 = bundle.getFloat(dc8.c, -1.0f);
            if (f2 == -1.0f) {
                return new dc8();
            }
            return new dc8(f2);
        }
        String str5 = gj5.d;
        if (bundle.getInt(str, -1) != 0) {
            z2 = false;
        }
        a7i.f(z2);
        if (bundle.getBoolean(gj5.d, false)) {
            return new gj5(bundle.getBoolean(gj5.e, false));
        }
        return new gj5();
    }

    public abstract boolean b();

    public abstract Bundle c();
}
