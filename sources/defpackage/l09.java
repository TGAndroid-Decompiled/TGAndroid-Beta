package defpackage;

import java.util.Locale;
public final class l09 implements gt7, it7 {
    public final byte a;
    public final q09 b;

    public l09(q09 q09Var, byte b) {
        this.a = b;
        this.b = q09Var;
    }

    @Override
    public final String c(int i) {
        byte b = this.a;
        q09 q09Var = this.b;
        switch (b) {
            case 0:
                if (q09Var.P) {
                    return xd6.a0("MilesShort", null, 2131748173, Integer.valueOf(i));
                }
                return xd6.a0("KMetersShort", null, 2131748807, Integer.valueOf(i));
            default:
                if (q09Var.P) {
                    if (i == 1) {
                        return xd6.a0("FootsShort", null, 2131750553, 250);
                    }
                    if (i > 1) {
                        i--;
                    }
                    Locale locale = Locale.US;
                    return jl9.j(i, ".");
                } else if (i == 1) {
                    return xd6.a0("MetersShort", null, 2131748188, 50);
                } else {
                    if (i > 1) {
                        i--;
                    }
                    return xd6.a0("MetersShort", null, 2131748188, Integer.valueOf(i * 100));
                }
        }
    }

    @Override
    public final void e(kt7 kt7Var, int i) {
        q09 q09Var = this.b;
        try {
            q09Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        q09Var.c(true);
    }
}
