package defpackage;

import android.os.Bundle;
public abstract class c89 {
    public static final String a;

    static {
        String str = hic.a;
        a = "0";
    }

    public static c89 a(Bundle bundle) {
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
                    pf6.i(ep9.j(i, "Unknown RatingType: "));
                    return null;
                }
                String str3 = y0b.d;
                if (bundle.getInt(str, -1) == 2) {
                    z = true;
                }
                v2f.f(z);
                int i2 = bundle.getInt(y0b.d, 5);
                float f = bundle.getFloat(y0b.e, -1.0f);
                if (f == -1.0f) {
                    return new y0b(i2);
                }
                return new y0b(i2, f);
            }
            String str4 = ub8.c;
            if (bundle.getInt(str, -1) == 1) {
                z = true;
            }
            v2f.f(z);
            float f2 = bundle.getFloat(ub8.c, -1.0f);
            if (f2 == -1.0f) {
                return new ub8();
            }
            return new ub8(f2);
        }
        String str5 = qj5.d;
        if (bundle.getInt(str, -1) != 0) {
            z2 = false;
        }
        v2f.f(z2);
        if (bundle.getBoolean(qj5.d, false)) {
            return new qj5(bundle.getBoolean(qj5.e, false));
        }
        return new qj5();
    }

    public abstract boolean b();

    public abstract Bundle c();
}
