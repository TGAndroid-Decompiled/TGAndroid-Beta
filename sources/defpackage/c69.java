package defpackage;

import java.util.Locale;
public final class c69 implements ly7, ny7 {
    public final byte a;
    public final h69 b;

    public c69(h69 h69Var, byte b) {
        this.a = b;
        this.b = h69Var;
    }

    @Override
    public final String c(int i) {
        byte b = this.a;
        h69 h69Var = this.b;
        switch (b) {
            case 0:
                if (h69Var.P) {
                    return ii6.a0("MilesShort", null, 2131748138, Integer.valueOf(i));
                }
                return ii6.a0("KMetersShort", null, 2131748782, Integer.valueOf(i));
            default:
                if (h69Var.P) {
                    if (i == 1) {
                        return ii6.a0("FootsShort", null, 2131750555, 250);
                    }
                    if (i > 1) {
                        i--;
                    }
                    Locale locale = Locale.US;
                    return qs9.j(i, ".");
                } else if (i == 1) {
                    return ii6.a0("MetersShort", null, 2131748153, 50);
                } else {
                    if (i > 1) {
                        i--;
                    }
                    return ii6.a0("MetersShort", null, 2131748153, Integer.valueOf(i * 100));
                }
        }
    }

    @Override
    public final void k(py7 py7Var, int i) {
        h69 h69Var = this.b;
        try {
            h69Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        h69Var.c(true);
    }
}
