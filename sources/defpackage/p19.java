package defpackage;

import java.util.Locale;
public final class p19 implements lu7, nu7 {
    public final byte a;
    public final u19 b;

    public p19(u19 u19Var, byte b) {
        this.a = b;
        this.b = u19Var;
    }

    @Override
    public final String c(int i) {
        byte b = this.a;
        u19 u19Var = this.b;
        switch (b) {
            case 0:
                if (u19Var.P) {
                    return ue6.a0("MilesShort", null, 2131748173, Integer.valueOf(i));
                }
                return ue6.a0("KMetersShort", null, 2131748807, Integer.valueOf(i));
            default:
                if (u19Var.P) {
                    if (i == 1) {
                        return ue6.a0("FootsShort", null, 2131750553, 250);
                    }
                    if (i > 1) {
                        i--;
                    }
                    Locale locale = Locale.US;
                    return nm9.j(i, ".");
                } else if (i == 1) {
                    return ue6.a0("MetersShort", null, 2131748188, 50);
                } else {
                    if (i > 1) {
                        i--;
                    }
                    return ue6.a0("MetersShort", null, 2131748188, Integer.valueOf(i * 100));
                }
        }
    }

    @Override
    public final void e(pu7 pu7Var, int i) {
        u19 u19Var = this.b;
        try {
            u19Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        u19Var.c(true);
    }
}
