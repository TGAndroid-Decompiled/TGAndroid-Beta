package defpackage;

import android.os.Bundle;
public abstract class u99 {
    public static final String a;

    static {
        String str = dkc.a;
        a = "0";
    }

    public static u99 a(Bundle bundle) {
        String str = a;
        int i = bundle.getInt(str, -1);
        boolean z = false;
        boolean z2 = true;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        String str2 = ezb.d;
                        if (bundle.getInt(str, -1) != 3) {
                            z2 = false;
                        }
                        u4f.f(z2);
                        if (bundle.getBoolean(ezb.d, false)) {
                            return new ezb(bundle.getBoolean(ezb.e, false));
                        }
                        return new ezb();
                    }
                    eg6.i(to9.k(i, "Unknown RatingType: "));
                    return null;
                }
                String str3 = u2b.d;
                if (bundle.getInt(str, -1) == 2) {
                    z = true;
                }
                u4f.f(z);
                int i2 = bundle.getInt(u2b.d, 5);
                float f = bundle.getFloat(u2b.e, -1.0f);
                if (f == -1.0f) {
                    return new u2b(i2);
                }
                return new u2b(i2, f);
            }
            String str4 = jd8.c;
            if (bundle.getInt(str, -1) == 1) {
                z = true;
            }
            u4f.f(z);
            float f2 = bundle.getFloat(jd8.c, -1.0f);
            if (f2 == -1.0f) {
                return new jd8();
            }
            return new jd8(f2);
        }
        String str5 = ek5.d;
        if (bundle.getInt(str, -1) != 0) {
            z2 = false;
        }
        u4f.f(z2);
        if (bundle.getBoolean(ek5.d, false)) {
            return new ek5(bundle.getBoolean(ek5.e, false));
        }
        return new ek5();
    }

    public abstract boolean b();

    public abstract Bundle c();
}
