package defpackage;

import android.os.Bundle;
public abstract class nj9 {
    public static final String a;

    static {
        String str = swc.a;
        a = "0";
    }

    public static nj9 a(Bundle bundle) {
        String str = a;
        int i = bundle.getInt(str, -1);
        boolean z = false;
        boolean z2 = true;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        String str2 = uac.d;
                        if (bundle.getInt(str, -1) != 3) {
                            z2 = false;
                        }
                        tjf.f(z2);
                        if (bundle.getBoolean(uac.d, false)) {
                            return new uac(bundle.getBoolean(uac.e, false));
                        }
                        return new uac();
                    }
                    to6.k(bxb.i(i, "Unknown RatingType: "));
                    return null;
                }
                String str3 = vdb.d;
                if (bundle.getInt(str, -1) == 2) {
                    z = true;
                }
                tjf.f(z);
                int i2 = bundle.getInt(vdb.d, 5);
                float f = bundle.getFloat(vdb.e, -1.0f);
                if (f == -1.0f) {
                    return new vdb(i2);
                }
                return new vdb(i2, f);
            }
            String str4 = pm8.c;
            if (bundle.getInt(str, -1) == 1) {
                z = true;
            }
            tjf.f(z);
            float f2 = bundle.getFloat(pm8.c, -1.0f);
            if (f2 == -1.0f) {
                return new pm8();
            }
            return new pm8(f2);
        }
        String str5 = cs5.d;
        if (bundle.getInt(str, -1) != 0) {
            z2 = false;
        }
        tjf.f(z2);
        if (bundle.getBoolean(cs5.d, false)) {
            return new cs5(bundle.getBoolean(cs5.e, false));
        }
        return new cs5();
    }

    public abstract boolean b();

    public abstract Bundle c();
}
