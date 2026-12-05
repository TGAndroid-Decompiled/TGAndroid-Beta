package defpackage;

import android.os.Bundle;
public abstract class l99 {
    public static final String a;

    static {
        String str = wjc.a;
        a = "0";
    }

    public static l99 a(Bundle bundle) {
        String str = a;
        int i = bundle.getInt(str, -1);
        boolean z = false;
        boolean z2 = true;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        String str2 = xyb.d;
                        if (bundle.getInt(str, -1) != 3) {
                            z2 = false;
                        }
                        q4f.f(z2);
                        if (bundle.getBoolean(xyb.d, false)) {
                            return new xyb(bundle.getBoolean(xyb.e, false));
                        }
                        return new xyb();
                    }
                    zf6.i(io9.j(i, "Unknown RatingType: "));
                    return null;
                }
                String str3 = l2b.d;
                if (bundle.getInt(str, -1) == 2) {
                    z = true;
                }
                q4f.f(z);
                int i2 = bundle.getInt(l2b.d, 5);
                float f = bundle.getFloat(l2b.e, -1.0f);
                if (f == -1.0f) {
                    return new l2b(i2);
                }
                return new l2b(i2, f);
            }
            String str4 = cd8.c;
            if (bundle.getInt(str, -1) == 1) {
                z = true;
            }
            q4f.f(z);
            float f2 = bundle.getFloat(cd8.c, -1.0f);
            if (f2 == -1.0f) {
                return new cd8();
            }
            return new cd8(f2);
        }
        String str5 = yj5.d;
        if (bundle.getInt(str, -1) != 0) {
            z2 = false;
        }
        q4f.f(z2);
        if (bundle.getBoolean(yj5.d, false)) {
            return new yj5(bundle.getBoolean(yj5.e, false));
        }
        return new yj5();
    }

    public abstract boolean b();

    public abstract Bundle c();
}
