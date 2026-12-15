package defpackage;

import java.util.Locale;
public final class b69 implements ky7, my7 {
    public final byte a;
    public final g69 b;

    public b69(g69 g69Var, byte b) {
        this.a = b;
        this.b = g69Var;
    }

    @Override
    public final String c(int i) {
        byte b = this.a;
        g69 g69Var = this.b;
        switch (b) {
            case 0:
                if (g69Var.P) {
                    return hi6.a0("MilesShort", null, 2131748138, Integer.valueOf(i));
                }
                return hi6.a0("KMetersShort", null, 2131748782, Integer.valueOf(i));
            default:
                if (g69Var.P) {
                    if (i == 1) {
                        return hi6.a0("FootsShort", null, 2131750555, 250);
                    }
                    if (i > 1) {
                        i--;
                    }
                    Locale locale = Locale.US;
                    return ps9.j(i, ".");
                } else if (i == 1) {
                    return hi6.a0("MetersShort", null, 2131748153, 50);
                } else {
                    if (i > 1) {
                        i--;
                    }
                    return hi6.a0("MetersShort", null, 2131748153, Integer.valueOf(i * 100));
                }
        }
    }

    @Override
    public final void k(oy7 oy7Var, int i) {
        g69 g69Var = this.b;
        try {
            g69Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        g69Var.c(true);
    }
}
