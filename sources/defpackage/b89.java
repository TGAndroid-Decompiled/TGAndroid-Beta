package defpackage;

import android.os.Bundle;
public abstract class b89 {
    public static final String a;

    static {
        String str = gic.a;
        a = "0";
    }

    public static b89 a(Bundle bundle) {
        String str = a;
        int i = bundle.getInt(str, -1);
        boolean z = false;
        boolean z2 = true;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        String str2 = gxb.d;
                        if (bundle.getInt(str, -1) != 3) {
                            z2 = false;
                        }
                        v2f.f(z2);
                        if (bundle.getBoolean(gxb.d, false)) {
                            return new gxb(bundle.getBoolean(gxb.e, false));
                        }
                        return new gxb();
                    }
                    nf6.i(cn9.k(i, "Unknown RatingType: "));
                    return null;
                }
                String str3 = x0b.d;
                if (bundle.getInt(str, -1) == 2) {
                    z = true;
                }
                v2f.f(z);
                int i2 = bundle.getInt(x0b.d, 5);
                float f = bundle.getFloat(x0b.e, -1.0f);
                if (f == -1.0f) {
                    return new x0b(i2);
                }
                return new x0b(i2, f);
            }
            String str4 = tb8.c;
            if (bundle.getInt(str, -1) == 1) {
                z = true;
            }
            v2f.f(z);
            float f2 = bundle.getFloat(tb8.c, -1.0f);
            if (f2 == -1.0f) {
                return new tb8();
            }
            return new tb8(f2);
        }
        String str5 = oj5.d;
        if (bundle.getInt(str, -1) != 0) {
            z2 = false;
        }
        v2f.f(z2);
        if (bundle.getBoolean(oj5.d, false)) {
            return new oj5(bundle.getBoolean(oj5.e, false));
        }
        return new oj5();
    }

    public abstract boolean b();

    public abstract Bundle c();
}
