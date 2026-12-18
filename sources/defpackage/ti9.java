package defpackage;

import android.os.Bundle;
public abstract class ti9 {
    public static final String a;

    static {
        String str = ovc.a;
        a = "0";
    }

    public static ti9 a(Bundle bundle) {
        String str = a;
        int i = bundle.getInt(str, -1);
        boolean z = false;
        boolean z2 = true;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        String str2 = aac.d;
                        if (bundle.getInt(str, -1) != 3) {
                            z2 = false;
                        }
                        nif.f(z2);
                        if (bundle.getBoolean(aac.d, false)) {
                            return new aac(bundle.getBoolean(aac.e, false));
                        }
                        return new aac();
                    }
                    nn6.k(le9.l(i, "Unknown RatingType: "));
                    return null;
                }
                String str3 = xcb.d;
                if (bundle.getInt(str, -1) == 2) {
                    z = true;
                }
                nif.f(z);
                int i2 = bundle.getInt(xcb.d, 5);
                float f = bundle.getFloat(xcb.e, -1.0f);
                if (f == -1.0f) {
                    return new xcb(i2);
                }
                return new xcb(i2, f);
            }
            String str4 = dm8.c;
            if (bundle.getInt(str, -1) == 1) {
                z = true;
            }
            nif.f(z);
            float f2 = bundle.getFloat(dm8.c, -1.0f);
            if (f2 == -1.0f) {
                return new dm8();
            }
            return new dm8(f2);
        }
        String str5 = zq5.d;
        if (bundle.getInt(str, -1) != 0) {
            z2 = false;
        }
        nif.f(z2);
        if (bundle.getBoolean(zq5.d, false)) {
            return new zq5(bundle.getBoolean(zq5.e, false));
        }
        return new zq5();
    }

    public abstract boolean b();

    public abstract Bundle c();
}
