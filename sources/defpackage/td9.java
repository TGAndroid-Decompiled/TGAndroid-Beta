package defpackage;

import android.os.Bundle;
public abstract class td9 {
    public static final String a;

    static {
        String str = spc.a;
        a = "0";
    }

    public static td9 a(Bundle bundle) {
        String str = a;
        int i = bundle.getInt(str, -1);
        boolean z = false;
        boolean z2 = true;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        String str2 = f4c.d;
                        if (bundle.getInt(str, -1) != 3) {
                            z2 = false;
                        }
                        vaf.f(z2);
                        if (bundle.getBoolean(f4c.d, false)) {
                            return new f4c(bundle.getBoolean(f4c.e, false));
                        }
                        return new f4c();
                    }
                    vi6.i(nu9.k(i, "Unknown RatingType: "));
                    return null;
                }
                String str3 = w6b.d;
                if (bundle.getInt(str, -1) == 2) {
                    z = true;
                }
                vaf.f(z);
                int i2 = bundle.getInt(w6b.d, 5);
                float f = bundle.getFloat(w6b.e, -1.0f);
                if (f == -1.0f) {
                    return new w6b(i2);
                }
                return new w6b(i2, f);
            }
            String str4 = bh8.c;
            if (bundle.getInt(str, -1) == 1) {
                z = true;
            }
            vaf.f(z);
            float f2 = bundle.getFloat(bh8.c, -1.0f);
            if (f2 == -1.0f) {
                return new bh8();
            }
            return new bh8(f2);
        }
        String str5 = sm5.d;
        if (bundle.getInt(str, -1) != 0) {
            z2 = false;
        }
        vaf.f(z2);
        if (bundle.getBoolean(sm5.d, false)) {
            return new sm5(bundle.getBoolean(sm5.e, false));
        }
        return new sm5();
    }

    public abstract boolean b();

    public abstract Bundle c();
}
