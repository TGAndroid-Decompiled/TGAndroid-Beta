package defpackage;

import android.os.Bundle;
public abstract class ik9 {
    public static final String a;

    static {
        String str = ghe.a;
        a = "0";
    }

    public static ik9 a(Bundle bundle) {
        String str = a;
        int i = bundle.getInt(str, -1);
        boolean z = false;
        boolean z2 = true;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        String str2 = gvd.d;
                        if (bundle.getInt(str, -1) != 3) {
                            z2 = false;
                        }
                        i4h.f(z2);
                        if (bundle.getBoolean(gvd.d, false)) {
                            return new gvd(bundle.getBoolean(gvd.e, false));
                        }
                        return new gvd();
                    }
                    po6.j(ayb.i(i, "Unknown RatingType: "));
                    return null;
                }
                String str3 = oeb.d;
                if (bundle.getInt(str, -1) == 2) {
                    z = true;
                }
                i4h.f(z);
                int i2 = bundle.getInt(oeb.d, 5);
                float f = bundle.getFloat(oeb.e, -1.0f);
                if (f == -1.0f) {
                    return new oeb(i2);
                }
                return new oeb(i2, f);
            }
            String str4 = ln8.c;
            if (bundle.getInt(str, -1) == 1) {
                z = true;
            }
            i4h.f(z);
            float f2 = bundle.getFloat(ln8.c, -1.0f);
            if (f2 == -1.0f) {
                return new ln8();
            }
            return new ln8(f2);
        }
        String str5 = xr5.d;
        if (bundle.getInt(str, -1) != 0) {
            z2 = false;
        }
        i4h.f(z2);
        if (bundle.getBoolean(xr5.d, false)) {
            return new xr5(bundle.getBoolean(xr5.e, false));
        }
        return new xr5();
    }

    public abstract boolean b();

    public abstract Bundle c();
}
