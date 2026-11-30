package defpackage;

import android.os.Bundle;
public abstract class a59 {
    public static final String a;

    static {
        String str = xec.a;
        a = "0";
    }

    public static a59 a(Bundle bundle) {
        String str = a;
        int i = bundle.getInt(str, -1);
        boolean z = false;
        boolean z2 = true;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        String str2 = aub.d;
                        if (bundle.getInt(str, -1) != 3) {
                            z2 = false;
                        }
                        yye.f(z2);
                        if (bundle.getBoolean(aub.d, false)) {
                            return new aub(bundle.getBoolean(aub.e, false));
                        }
                        return new aub();
                    }
                    kr5.i(ck9.k(i, "Unknown RatingType: "));
                    return null;
                }
                String str3 = txa.d;
                if (bundle.getInt(str, -1) == 2) {
                    z = true;
                }
                yye.f(z);
                int i2 = bundle.getInt(txa.d, 5);
                float f = bundle.getFloat(txa.e, -1.0f);
                if (f == -1.0f) {
                    return new txa(i2);
                }
                return new txa(i2, f);
            }
            String str4 = s88.c;
            if (bundle.getInt(str, -1) == 1) {
                z = true;
            }
            yye.f(z);
            float f2 = bundle.getFloat(s88.c, -1.0f);
            if (f2 == -1.0f) {
                return new s88();
            }
            return new s88(f2);
        }
        String str5 = tg5.d;
        if (bundle.getInt(str, -1) != 0) {
            z2 = false;
        }
        yye.f(z2);
        if (bundle.getBoolean(tg5.d, false)) {
            return new tg5(bundle.getBoolean(tg5.e, false));
        }
        return new tg5();
    }

    public abstract boolean b();

    public abstract Bundle c();
}
