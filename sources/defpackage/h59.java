package defpackage;

import android.os.Bundle;
public abstract class h59 {
    public static final String a;

    static {
        String str = ifc.a;
        a = "0";
    }

    public static h59 a(Bundle bundle) {
        String str = a;
        int i = bundle.getInt(str, -1);
        boolean z = false;
        boolean z2 = true;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        String str2 = mub.d;
                        if (bundle.getInt(str, -1) != 3) {
                            z2 = false;
                        }
                        kze.f(z2);
                        if (bundle.getBoolean(mub.d, false)) {
                            return new mub(bundle.getBoolean(mub.e, false));
                        }
                        return new mub();
                    }
                    no5.i(mk9.k(i, "Unknown RatingType: "));
                    return null;
                }
                String str3 = aya.d;
                if (bundle.getInt(str, -1) == 2) {
                    z = true;
                }
                kze.f(z);
                int i2 = bundle.getInt(aya.d, 5);
                float f = bundle.getFloat(aya.e, -1.0f);
                if (f == -1.0f) {
                    return new aya(i2);
                }
                return new aya(i2, f);
            }
            String str4 = d98.c;
            if (bundle.getInt(str, -1) == 1) {
                z = true;
            }
            kze.f(z);
            float f2 = bundle.getFloat(d98.c, -1.0f);
            if (f2 == -1.0f) {
                return new d98();
            }
            return new d98(f2);
        }
        String str5 = oh5.d;
        if (bundle.getInt(str, -1) != 0) {
            z2 = false;
        }
        kze.f(z2);
        if (bundle.getBoolean(oh5.d, false)) {
            return new oh5(bundle.getBoolean(oh5.e, false));
        }
        return new oh5();
    }

    public abstract boolean b();

    public abstract Bundle c();
}
