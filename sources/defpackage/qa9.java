package defpackage;

import android.os.Bundle;
public abstract class qa9 {
    public static final String a;

    static {
        String str = nkc.a;
        a = "0";
    }

    public static qa9 a(Bundle bundle) {
        String str = a;
        int i = bundle.getInt(str, -1);
        boolean z = false;
        boolean z2 = true;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        String str2 = tzb.d;
                        if (bundle.getInt(str, -1) != 3) {
                            z2 = false;
                        }
                        g5f.f(z2);
                        if (bundle.getBoolean(tzb.d, false)) {
                            return new tzb(bundle.getBoolean(tzb.e, false));
                        }
                        return new tzb();
                    }
                    ih6.i(gp9.k(i, "Unknown RatingType: "));
                    return null;
                }
                String str3 = l3b.d;
                if (bundle.getInt(str, -1) == 2) {
                    z = true;
                }
                g5f.f(z);
                int i2 = bundle.getInt(l3b.d, 5);
                float f = bundle.getFloat(l3b.e, -1.0f);
                if (f == -1.0f) {
                    return new l3b(i2);
                }
                return new l3b(i2, f);
            }
            String str4 = fe8.c;
            if (bundle.getInt(str, -1) == 1) {
                z = true;
            }
            g5f.f(z);
            float f2 = bundle.getFloat(fe8.c, -1.0f);
            if (f2 == -1.0f) {
                return new fe8();
            }
            return new fe8(f2);
        }
        String str5 = hl5.d;
        if (bundle.getInt(str, -1) != 0) {
            z2 = false;
        }
        g5f.f(z2);
        if (bundle.getBoolean(hl5.d, false)) {
            return new hl5(bundle.getBoolean(hl5.e, false));
        }
        return new hl5();
    }

    public abstract boolean b();

    public abstract Bundle c();
}
