package defpackage;

import android.os.Bundle;
public abstract class ub9 {
    public static final String a;

    static {
        String str = nmc.a;
        a = "0";
    }

    public static ub9 a(Bundle bundle) {
        String str = a;
        int i = bundle.getInt(str, -1);
        boolean z = false;
        boolean z2 = true;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        String str2 = r1c.d;
                        if (bundle.getInt(str, -1) != 3) {
                            z2 = false;
                        }
                        k7f.f(z2);
                        if (bundle.getBoolean(r1c.d, false)) {
                            return new r1c(bundle.getBoolean(r1c.e, false));
                        }
                        return new r1c();
                    }
                    gi6.j(ps9.j(i, "Unknown RatingType: "));
                    return null;
                }
                String str3 = a5b.d;
                if (bundle.getInt(str, -1) == 2) {
                    z = true;
                }
                k7f.f(z);
                int i2 = bundle.getInt(a5b.d, 5);
                float f = bundle.getFloat(a5b.e, -1.0f);
                if (f == -1.0f) {
                    return new a5b(i2);
                }
                return new a5b(i2, f);
            }
            String str4 = kf8.c;
            if (bundle.getInt(str, -1) == 1) {
                z = true;
            }
            k7f.f(z);
            float f2 = bundle.getFloat(kf8.c, -1.0f);
            if (f2 == -1.0f) {
                return new kf8();
            }
            return new kf8(f2);
        }
        String str5 = em5.d;
        if (bundle.getInt(str, -1) != 0) {
            z2 = false;
        }
        k7f.f(z2);
        if (bundle.getBoolean(em5.d, false)) {
            return new em5(bundle.getBoolean(em5.e, false));
        }
        return new em5();
    }

    public abstract boolean b();

    public abstract Bundle c();
}
