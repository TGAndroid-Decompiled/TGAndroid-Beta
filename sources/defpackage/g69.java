package defpackage;

import android.os.Bundle;
public abstract class g69 {
    public static final String a;

    static {
        String str = egc.a;
        a = "0";
    }

    public static g69 a(Bundle bundle) {
        String str = a;
        int i = bundle.getInt(str, -1);
        boolean z = false;
        boolean z2 = true;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        String str2 = hvb.d;
                        if (bundle.getInt(str, -1) != 3) {
                            z2 = false;
                        }
                        u0f.f(z2);
                        if (bundle.getBoolean(hvb.d, false)) {
                            return new hvb(bundle.getBoolean(hvb.e, false));
                        }
                        return new hvb();
                    }
                    wd6.i(jl9.j(i, "Unknown RatingType: "));
                    return null;
                }
                String str3 = aza.d;
                if (bundle.getInt(str, -1) == 2) {
                    z = true;
                }
                u0f.f(z);
                int i2 = bundle.getInt(aza.d, 5);
                float f = bundle.getFloat(aza.e, -1.0f);
                if (f == -1.0f) {
                    return new aza(i2);
                }
                return new aza(i2, f);
            }
            String str4 = z98.c;
            if (bundle.getInt(str, -1) == 1) {
                z = true;
            }
            u0f.f(z);
            float f2 = bundle.getFloat(z98.c, -1.0f);
            if (f2 == -1.0f) {
                return new z98();
            }
            return new z98(f2);
        }
        String str5 = xh5.d;
        if (bundle.getInt(str, -1) != 0) {
            z2 = false;
        }
        u0f.f(z2);
        if (bundle.getBoolean(xh5.d, false)) {
            return new xh5(bundle.getBoolean(xh5.e, false));
        }
        return new xh5();
    }

    public abstract boolean b();

    public abstract Bundle c();
}
