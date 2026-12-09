package defpackage;

import java.util.Locale;
public final class h59 implements xx7, zx7 {
    public final byte a;
    public final m59 b;

    public h59(m59 m59Var, byte b) {
        this.a = b;
        this.b = m59Var;
    }

    @Override
    public final String d(int i) {
        byte b = this.a;
        m59 m59Var = this.b;
        switch (b) {
            case 0:
                if (m59Var.P) {
                    return kh6.a0("MilesShort", null, 2131748162, Integer.valueOf(i));
                }
                return kh6.a0("KMetersShort", null, 2131748799, Integer.valueOf(i));
            default:
                if (m59Var.P) {
                    if (i == 1) {
                        return kh6.a0("FootsShort", null, 2131750554, 250);
                    }
                    if (i > 1) {
                        i--;
                    }
                    Locale locale = Locale.US;
                    return op9.k(i, ".");
                } else if (i == 1) {
                    return kh6.a0("MetersShort", null, 2131748177, 50);
                } else {
                    if (i > 1) {
                        i--;
                    }
                    return kh6.a0("MetersShort", null, 2131748177, Integer.valueOf(i * 100));
                }
        }
    }

    @Override
    public final void i(by7 by7Var, int i) {
        m59 m59Var = this.b;
        try {
            m59Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        m59Var.c(true);
    }
}
