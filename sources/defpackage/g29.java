package defpackage;

import java.util.Locale;
public final class g29 implements bv7, dv7 {
    public final byte a;
    public final l29 b;

    public g29(l29 l29Var, byte b) {
        this.a = b;
        this.b = l29Var;
    }

    @Override
    public final String c(int i) {
        byte b = this.a;
        l29 l29Var = this.b;
        switch (b) {
            case 0:
                if (l29Var.P) {
                    return pf6.a0("MilesShort", null, 2131748170, Integer.valueOf(i));
                }
                return pf6.a0("KMetersShort", null, 2131748807, Integer.valueOf(i));
            default:
                if (l29Var.P) {
                    if (i == 1) {
                        return pf6.a0("FootsShort", null, 2131750553, 250);
                    }
                    if (i > 1) {
                        i--;
                    }
                    Locale locale = Locale.US;
                    return dn9.k(i, ".");
                } else if (i == 1) {
                    return pf6.a0("MetersShort", null, 2131748185, 50);
                } else {
                    if (i > 1) {
                        i--;
                    }
                    return pf6.a0("MetersShort", null, 2131748185, Integer.valueOf(i * 100));
                }
        }
    }

    @Override
    public final void e(fv7 fv7Var, int i) {
        l29 l29Var = this.b;
        try {
            l29Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        l29Var.c(true);
    }
}
