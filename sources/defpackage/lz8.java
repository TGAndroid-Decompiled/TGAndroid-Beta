package defpackage;

import java.util.Locale;
public final class lz8 implements js7, ls7 {
    public final byte a;
    public final qz8 b;

    public lz8(qz8 qz8Var, byte b) {
        this.a = b;
        this.b = qz8Var;
    }

    @Override
    public final String c(int i) {
        byte b = this.a;
        qz8 qz8Var = this.b;
        switch (b) {
            case 0:
                if (qz8Var.P) {
                    return nd6.a0("MilesShort", null, 2131748149, Integer.valueOf(i));
                }
                return nd6.a0("KMetersShort", null, 2131748783, Integer.valueOf(i));
            default:
                if (qz8Var.P) {
                    if (i == 1) {
                        return nd6.a0("FootsShort", null, 2131750529, 250);
                    }
                    if (i > 1) {
                        i--;
                    }
                    Locale locale = Locale.US;
                    return mk9.k(i, ".");
                } else if (i == 1) {
                    return nd6.a0("MetersShort", null, 2131748164, 50);
                } else {
                    if (i > 1) {
                        i--;
                    }
                    return nd6.a0("MetersShort", null, 2131748164, Integer.valueOf(i * 100));
                }
        }
    }

    @Override
    public final void e(ns7 ns7Var, int i) {
        qz8 qz8Var = this.b;
        try {
            qz8Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        qz8Var.c(true);
    }
}
