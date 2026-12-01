package defpackage;

import android.os.Bundle;
public abstract class k79 {
    public static final String a;

    static {
        String str = mhc.a;
        a = "0";
    }

    public static k79 a(Bundle bundle) {
        String str = a;
        int i = bundle.getInt(str, -1);
        boolean z = false;
        boolean z2 = true;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        String str2 = owb.d;
                        if (bundle.getInt(str, -1) != 3) {
                            z2 = false;
                        }
                        y1f.f(z2);
                        if (bundle.getBoolean(owb.d, false)) {
                            return new owb(bundle.getBoolean(owb.e, false));
                        }
                        return new owb();
                    }
                    te6.i(nm9.j(i, "Unknown RatingType: "));
                    return null;
                }
                String str3 = f0b.d;
                if (bundle.getInt(str, -1) == 2) {
                    z = true;
                }
                y1f.f(z);
                int i2 = bundle.getInt(f0b.d, 5);
                float f = bundle.getFloat(f0b.e, -1.0f);
                if (f == -1.0f) {
                    return new f0b(i2);
                }
                return new f0b(i2, f);
            }
            String str4 = eb8.c;
            if (bundle.getInt(str, -1) == 1) {
                z = true;
            }
            y1f.f(z);
            float f2 = bundle.getFloat(eb8.c, -1.0f);
            if (f2 == -1.0f) {
                return new eb8();
            }
            return new eb8(f2);
        }
        String str5 = ui5.d;
        if (bundle.getInt(str, -1) != 0) {
            z2 = false;
        }
        y1f.f(z2);
        if (bundle.getBoolean(ui5.d, false)) {
            return new ui5(bundle.getBoolean(ui5.e, false));
        }
        return new ui5();
    }

    public abstract boolean b();

    public abstract Bundle c();
}
