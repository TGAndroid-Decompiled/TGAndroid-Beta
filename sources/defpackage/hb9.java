package defpackage;

import android.os.Bundle;
public abstract class hb9 {
    public static final String a;

    static {
        String str = t7f.a;
        a = "0";
    }

    public static hb9 a(Bundle bundle) {
        String str = a;
        int i = bundle.getInt(str, -1);
        boolean z = false;
        boolean z2 = true;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        String str2 = lme.d;
                        if (bundle.getInt(str, -1) != 3) {
                            z2 = false;
                        }
                        evh.f(z2);
                        if (bundle.getBoolean(lme.d, false)) {
                            return new lme(bundle.getBoolean(lme.e, false));
                        }
                        return new lme();
                    }
                    ji6.l(emb.j(i, "Unknown RatingType: "));
                    return null;
                }
                String str3 = k3b.d;
                if (bundle.getInt(str, -1) == 2) {
                    z = true;
                }
                evh.f(z);
                int i2 = bundle.getInt(k3b.d, 5);
                float f = bundle.getFloat(k3b.e, -1.0f);
                if (f == -1.0f) {
                    return new k3b(i2);
                }
                return new k3b(i2, f);
            }
            String str4 = hf8.c;
            if (bundle.getInt(str, -1) == 1) {
                z = true;
            }
            evh.f(z);
            float f2 = bundle.getFloat(hf8.c, -1.0f);
            if (f2 == -1.0f) {
                return new hf8();
            }
            return new hf8(f2);
        }
        String str5 = im5.d;
        if (bundle.getInt(str, -1) != 0) {
            z2 = false;
        }
        evh.f(z2);
        if (bundle.getBoolean(im5.d, false)) {
            return new im5(bundle.getBoolean(im5.e, false));
        }
        return new im5();
    }

    public abstract boolean b();

    public abstract Bundle c();
}
