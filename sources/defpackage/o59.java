package defpackage;

import java.util.Locale;
public final class o59 implements sy7, uy7 {
    public final byte a;
    public final q59 b;

    public o59(q59 q59Var, byte b) {
        this.a = b;
        this.b = q59Var;
    }

    @Override
    public final String b(int i) {
        byte b = this.a;
        q59 q59Var = this.b;
        switch (b) {
            case 0:
                if (q59Var.S) {
                    return ki6.a0("MilesShort", null, 2131748061, Integer.valueOf(i));
                }
                return ki6.a0("KMetersShort", null, 2131748703, Integer.valueOf(i));
            default:
                if (q59Var.S) {
                    if (i == 1) {
                        return ki6.a0("FootsShort", null, 2131750519, 250);
                    }
                    if (i > 1) {
                        i--;
                    }
                    Locale locale = Locale.US;
                    return emb.j(i, ".");
                } else if (i == 1) {
                    return ki6.a0("MetersShort", null, 2131748076, 50);
                } else {
                    if (i > 1) {
                        i--;
                    }
                    return ki6.a0("MetersShort", null, 2131748076, Integer.valueOf(i * 100));
                }
        }
    }

    @Override
    public final void f(wy7 wy7Var, int i) {
        q59 q59Var = this.b;
        try {
            q59Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        q59Var.c(true);
    }
}
