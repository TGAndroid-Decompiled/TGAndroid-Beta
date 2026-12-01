package defpackage;

import android.os.Bundle;
public abstract class f79 {
    public static final String a;

    static {
        String str = ghc.a;
        a = "0";
    }

    public static f79 a(Bundle bundle) {
        String str = a;
        int i = bundle.getInt(str, -1);
        boolean z = false;
        boolean z2 = true;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        String str2 = jwb.d;
                        if (bundle.getInt(str, -1) != 3) {
                            z2 = false;
                        }
                        u1f.f(z2);
                        if (bundle.getBoolean(jwb.d, false)) {
                            return new jwb(bundle.getBoolean(jwb.e, false));
                        }
                        return new jwb();
                    }
                    te6.j(jm9.j(i, "Unknown RatingType: "));
                    return null;
                }
                String str3 = b0b.d;
                if (bundle.getInt(str, -1) == 2) {
                    z = true;
                }
                u1f.f(z);
                int i2 = bundle.getInt(b0b.d, 5);
                float f = bundle.getFloat(b0b.e, -1.0f);
                if (f == -1.0f) {
                    return new b0b(i2);
                }
                return new b0b(i2, f);
            }
            String str4 = ab8.c;
            if (bundle.getInt(str, -1) == 1) {
                z = true;
            }
            u1f.f(z);
            float f2 = bundle.getFloat(ab8.c, -1.0f);
            if (f2 == -1.0f) {
                return new ab8();
            }
            return new ab8(f2);
        }
        String str5 = ui5.d;
        if (bundle.getInt(str, -1) != 0) {
            z2 = false;
        }
        u1f.f(z2);
        if (bundle.getBoolean(ui5.d, false)) {
            return new ui5(bundle.getBoolean(ui5.e, false));
        }
        return new ui5();
    }

    public abstract boolean b();

    public abstract Bundle c();
}
