package defpackage;

import java.util.Locale;
public final class pd9 implements p58, r58 {
    public final byte a;
    public final ud9 b;

    public pd9(ud9 ud9Var, byte b) {
        this.a = b;
        this.b = ud9Var;
    }

    @Override
    public final String c(int i) {
        byte b = this.a;
        ud9 ud9Var = this.b;
        switch (b) {
            case 0:
                if (ud9Var.S) {
                    return uo6.a0("MilesShort", null, 2131748061, Integer.valueOf(i));
                }
                return uo6.a0("KMetersShort", null, 2131748703, Integer.valueOf(i));
            default:
                if (ud9Var.S) {
                    if (i == 1) {
                        return uo6.a0("FootsShort", null, 2131750519, 250);
                    }
                    if (i > 1) {
                        i--;
                    }
                    Locale locale = Locale.US;
                    return bxb.i(i, ".");
                } else if (i == 1) {
                    return uo6.a0("MetersShort", null, 2131748076, 50);
                } else {
                    if (i > 1) {
                        i--;
                    }
                    return uo6.a0("MetersShort", null, 2131748076, Integer.valueOf(i * 100));
                }
        }
    }

    @Override
    public final void g(t58 t58Var, int i) {
        ud9 ud9Var = this.b;
        try {
            ud9Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        ud9Var.c(true);
    }
}
