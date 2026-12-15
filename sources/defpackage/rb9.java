package defpackage;

import android.os.Bundle;
public abstract class rb9 {
    public static final String a;

    static {
        String str = gmc.a;
        a = "0";
    }

    public static rb9 a(Bundle bundle) {
        String str = a;
        int i = bundle.getInt(str, -1);
        boolean z = false;
        boolean z2 = true;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        String str2 = k1c.d;
                        if (bundle.getInt(str, -1) != 3) {
                            z2 = false;
                        }
                        a7f.f(z2);
                        if (bundle.getBoolean(k1c.d, false)) {
                            return new k1c(bundle.getBoolean(k1c.e, false));
                        }
                        return new k1c();
                    }
                    ei6.j(ms9.j(i, "Unknown RatingType: "));
                    return null;
                }
                String str3 = x4b.d;
                if (bundle.getInt(str, -1) == 2) {
                    z = true;
                }
                a7f.f(z);
                int i2 = bundle.getInt(x4b.d, 5);
                float f = bundle.getFloat(x4b.e, -1.0f);
                if (f == -1.0f) {
                    return new x4b(i2);
                }
                return new x4b(i2, f);
            }
            String str4 = hf8.c;
            if (bundle.getInt(str, -1) == 1) {
                z = true;
            }
            a7f.f(z);
            float f2 = bundle.getFloat(hf8.c, -1.0f);
            if (f2 == -1.0f) {
                return new hf8();
            }
            return new hf8(f2);
        }
        String str5 = cm5.d;
        if (bundle.getInt(str, -1) != 0) {
            z2 = false;
        }
        a7f.f(z2);
        if (bundle.getBoolean(cm5.d, false)) {
            return new cm5(bundle.getBoolean(cm5.e, false));
        }
        return new cm5();
    }

    public abstract boolean b();

    public abstract Bundle c();
}
