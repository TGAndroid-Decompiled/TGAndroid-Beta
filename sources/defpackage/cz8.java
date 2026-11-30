package defpackage;

import java.util.Locale;
public final class cz8 implements yr7, as7 {
    public final byte a;
    public final hz8 b;

    public cz8(hz8 hz8Var, byte b) {
        this.a = b;
        this.b = hz8Var;
    }

    @Override
    public final String c(int i) {
        byte b = this.a;
        hz8 hz8Var = this.b;
        switch (b) {
            case 0:
                if (hz8Var.P) {
                    return sc6.a0("MilesShort", null, 2131748173, Integer.valueOf(i));
                }
                return sc6.a0("KMetersShort", null, 2131748807, Integer.valueOf(i));
            default:
                if (hz8Var.P) {
                    if (i == 1) {
                        return sc6.a0("FootsShort", null, 2131750553, 250);
                    }
                    if (i > 1) {
                        i--;
                    }
                    Locale locale = Locale.US;
                    return ck9.k(i, ".");
                } else if (i == 1) {
                    return sc6.a0("MetersShort", null, 2131748188, 50);
                } else {
                    if (i > 1) {
                        i--;
                    }
                    return sc6.a0("MetersShort", null, 2131748188, Integer.valueOf(i * 100));
                }
        }
    }

    @Override
    public final void i(cs7 cs7Var, int i) {
        hz8 hz8Var = this.b;
        try {
            hz8Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        hz8Var.c(true);
    }
}
