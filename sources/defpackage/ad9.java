package defpackage;

import android.os.Bundle;
public abstract class ad9 {
    public static final String a;

    static {
        String str = lbf.a;
        a = "0";
    }

    public static ad9 a(Bundle bundle) {
        String str = a;
        int i = bundle.getInt(str, -1);
        boolean z = false;
        boolean z2 = true;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        String str2 = jpe.d;
                        if (bundle.getInt(str, -1) != 3) {
                            z2 = false;
                        }
                        wyh.f(z2);
                        if (bundle.getBoolean(jpe.d, false)) {
                            return new jpe(bundle.getBoolean(jpe.e, false));
                        }
                        return new jpe();
                    }
                    ej6.j(mob.j(i, "Unknown RatingType: "));
                    return null;
                }
                String str3 = d5b.d;
                if (bundle.getInt(str, -1) == 2) {
                    z = true;
                }
                wyh.f(z);
                int i2 = bundle.getInt(d5b.d, 5);
                float f = bundle.getFloat(d5b.e, -1.0f);
                if (f == -1.0f) {
                    return new d5b(i2);
                }
                return new d5b(i2, f);
            }
            String str4 = zg8.c;
            if (bundle.getInt(str, -1) == 1) {
                z = true;
            }
            wyh.f(z);
            float f2 = bundle.getFloat(zg8.c, -1.0f);
            if (f2 == -1.0f) {
                return new zg8();
            }
            return new zg8(f2);
        }
        String str5 = km5.d;
        if (bundle.getInt(str, -1) != 0) {
            z2 = false;
        }
        wyh.f(z2);
        if (bundle.getBoolean(km5.d, false)) {
            return new km5(bundle.getBoolean(km5.e, false));
        }
        return new km5();
    }

    public abstract boolean b();

    public abstract Bundle c();
}
