package defpackage;

import java.util.Locale;
public final class oe9 implements d68, f68 {
    public final byte a;
    public final te9 b;

    public oe9(te9 te9Var, byte b) {
        this.a = b;
        this.b = te9Var;
    }

    @Override
    public final String c(int i) {
        byte b = this.a;
        te9 te9Var = this.b;
        switch (b) {
            case 0:
                if (te9Var.S) {
                    return xo6.a0("MilesShort", null, 2131748058, Integer.valueOf(i));
                }
                return xo6.a0("KMetersShort", null, 2131748700, Integer.valueOf(i));
            default:
                if (te9Var.S) {
                    if (i == 1) {
                        return xo6.a0("FootsShort", null, 2131750519, 250);
                    }
                    if (i > 1) {
                        i--;
                    }
                    Locale locale = Locale.US;
                    return dg9.m(i, ".");
                } else if (i == 1) {
                    return xo6.a0("MetersShort", null, 2131748073, 50);
                } else {
                    if (i > 1) {
                        i--;
                    }
                    return xo6.a0("MetersShort", null, 2131748073, Integer.valueOf(i * 100));
                }
        }
    }

    @Override
    public final void g(h68 h68Var, int i) {
        te9 te9Var = this.b;
        try {
            te9Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        te9Var.c(true);
    }
}
