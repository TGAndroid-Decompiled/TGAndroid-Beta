package defpackage;

import android.os.Bundle;
public abstract class vb9 {
    public static final String a;

    static {
        String str = pmc.a;
        a = "0";
    }

    public static vb9 a(Bundle bundle) {
        String str = a;
        int i = bundle.getInt(str, -1);
        boolean z = false;
        boolean z2 = true;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        String str2 = t1c.d;
                        if (bundle.getInt(str, -1) != 3) {
                            z2 = false;
                        }
                        m7f.f(z2);
                        if (bundle.getBoolean(t1c.d, false)) {
                            return new t1c(bundle.getBoolean(t1c.e, false));
                        }
                        return new t1c();
                    }
                    hi6.j(qs9.j(i, "Unknown RatingType: "));
                    return null;
                }
                String str3 = b5b.d;
                if (bundle.getInt(str, -1) == 2) {
                    z = true;
                }
                m7f.f(z);
                int i2 = bundle.getInt(b5b.d, 5);
                float f = bundle.getFloat(b5b.e, -1.0f);
                if (f == -1.0f) {
                    return new b5b(i2);
                }
                return new b5b(i2, f);
            }
            String str4 = lf8.c;
            if (bundle.getInt(str, -1) == 1) {
                z = true;
            }
            m7f.f(z);
            float f2 = bundle.getFloat(lf8.c, -1.0f);
            if (f2 == -1.0f) {
                return new lf8();
            }
            return new lf8(f2);
        }
        String str5 = fm5.d;
        if (bundle.getInt(str, -1) != 0) {
            z2 = false;
        }
        m7f.f(z2);
        if (bundle.getBoolean(fm5.d, false)) {
            return new fm5(bundle.getBoolean(fm5.e, false));
        }
        return new fm5();
    }

    public abstract boolean b();

    public abstract Bundle c();
}
