package defpackage;

import android.os.Bundle;
public abstract class ok9 {
    public static final String a;

    static {
        String str = ayc.a;
        a = "0";
    }

    public static ok9 a(Bundle bundle) {
        String str = a;
        int i = bundle.getInt(str, -1);
        boolean z = false;
        boolean z2 = true;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        String str2 = ccc.d;
                        if (bundle.getInt(str, -1) != 3) {
                            z2 = false;
                        }
                        alf.f(z2);
                        if (bundle.getBoolean(ccc.d, false)) {
                            return new ccc(bundle.getBoolean(ccc.e, false));
                        }
                        return new ccc();
                    }
                    wo6.j(dg9.m(i, "Unknown RatingType: "));
                    return null;
                }
                String str3 = ueb.d;
                if (bundle.getInt(str, -1) == 2) {
                    z = true;
                }
                alf.f(z);
                int i2 = bundle.getInt(ueb.d, 5);
                float f = bundle.getFloat(ueb.e, -1.0f);
                if (f == -1.0f) {
                    return new ueb(i2);
                }
                return new ueb(i2, f);
            }
            String str4 = pn8.c;
            if (bundle.getInt(str, -1) == 1) {
                z = true;
            }
            alf.f(z);
            float f2 = bundle.getFloat(pn8.c, -1.0f);
            if (f2 == -1.0f) {
                return new pn8();
            }
            return new pn8(f2);
        }
        String str5 = gs5.d;
        if (bundle.getInt(str, -1) != 0) {
            z2 = false;
        }
        alf.f(z2);
        if (bundle.getBoolean(gs5.d, false)) {
            return new gs5(bundle.getBoolean(gs5.e, false));
        }
        return new gs5();
    }

    public abstract boolean b();

    public abstract Bundle c();
}
