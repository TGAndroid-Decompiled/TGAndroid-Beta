package defpackage;

import android.os.Bundle;
public abstract class i79 {
    public static final String a;

    static {
        String str = jhc.a;
        a = "0";
    }

    public static i79 a(Bundle bundle) {
        String str = a;
        int i = bundle.getInt(str, -1);
        boolean z = false;
        boolean z2 = true;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        String str2 = mwb.d;
                        if (bundle.getInt(str, -1) != 3) {
                            z2 = false;
                        }
                        x1f.f(z2);
                        if (bundle.getBoolean(mwb.d, false)) {
                            return new mwb(bundle.getBoolean(mwb.e, false));
                        }
                        return new mwb();
                    }
                    ue6.j(mm9.j(i, "Unknown RatingType: "));
                    return null;
                }
                String str3 = e0b.d;
                if (bundle.getInt(str, -1) == 2) {
                    z = true;
                }
                x1f.f(z);
                int i2 = bundle.getInt(e0b.d, 5);
                float f = bundle.getFloat(e0b.e, -1.0f);
                if (f == -1.0f) {
                    return new e0b(i2);
                }
                return new e0b(i2, f);
            }
            String str4 = db8.c;
            if (bundle.getInt(str, -1) == 1) {
                z = true;
            }
            x1f.f(z);
            float f2 = bundle.getFloat(db8.c, -1.0f);
            if (f2 == -1.0f) {
                return new db8();
            }
            return new db8(f2);
        }
        String str5 = vi5.d;
        if (bundle.getInt(str, -1) != 0) {
            z2 = false;
        }
        x1f.f(z2);
        if (bundle.getBoolean(vi5.d, false)) {
            return new vi5(bundle.getBoolean(vi5.e, false));
        }
        return new vi5();
    }

    public abstract boolean b();

    public abstract Bundle c();
}
