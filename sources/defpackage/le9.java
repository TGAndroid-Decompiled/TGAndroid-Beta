package defpackage;

import java.util.Locale;
public final class le9 implements y58, a68 {
    public final byte a;
    public final qe9 b;

    public le9(qe9 qe9Var, byte b) {
        this.a = b;
        this.b = qe9Var;
    }

    @Override
    public final String c(int i) {
        byte b = this.a;
        qe9 qe9Var = this.b;
        switch (b) {
            case 0:
                if (qe9Var.S) {
                    return qo6.a0("MilesShort", null, 2131748061, Integer.valueOf(i));
                }
                return qo6.a0("KMetersShort", null, 2131748703, Integer.valueOf(i));
            default:
                if (qe9Var.S) {
                    if (i == 1) {
                        return qo6.a0("FootsShort", null, 2131750519, 250);
                    }
                    if (i > 1) {
                        i--;
                    }
                    Locale locale = Locale.US;
                    return ayb.i(i, ".");
                } else if (i == 1) {
                    return qo6.a0("MetersShort", null, 2131748076, 50);
                } else {
                    if (i > 1) {
                        i--;
                    }
                    return qo6.a0("MetersShort", null, 2131748076, Integer.valueOf(i * 100));
                }
        }
    }

    @Override
    public final void f(c68 c68Var, int i) {
        qe9 qe9Var = this.b;
        try {
            qe9Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        qe9Var.c(true);
    }
}
