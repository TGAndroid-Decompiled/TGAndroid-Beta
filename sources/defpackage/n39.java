package defpackage;

import java.util.Locale;
public final class n39 implements lw7, nw7 {
    public final byte a;
    public final t39 b;

    public n39(t39 t39Var, byte b) {
        this.a = b;
        this.b = t39Var;
    }

    @Override
    public final String c(int i) {
        byte b = this.a;
        t39 t39Var = this.b;
        switch (b) {
            case 0:
                if (t39Var.P) {
                    return ag6.a0("MilesShort", null, 2131748170, Integer.valueOf(i));
                }
                return ag6.a0("KMetersShort", null, 2131748807, Integer.valueOf(i));
            default:
                if (t39Var.P) {
                    if (i == 1) {
                        return ag6.a0("FootsShort", null, 2131750553, 250);
                    }
                    if (i > 1) {
                        i--;
                    }
                    Locale locale = Locale.US;
                    return io9.j(i, ".");
                } else if (i == 1) {
                    return ag6.a0("MetersShort", null, 2131748185, 50);
                } else {
                    if (i > 1) {
                        i--;
                    }
                    return ag6.a0("MetersShort", null, 2131748185, Integer.valueOf(i * 100));
                }
        }
    }

    @Override
    public final void i(pw7 pw7Var, int i) {
        t39 t39Var = this.b;
        try {
            t39Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        t39Var.c(true);
    }
}
