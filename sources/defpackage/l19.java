package defpackage;

import java.util.Locale;
public final class l19 implements hu7, ju7 {
    public final byte a;
    public final q19 b;

    public l19(q19 q19Var, byte b) {
        this.a = b;
        this.b = q19Var;
    }

    @Override
    public final String c(int i) {
        byte b = this.a;
        q19 q19Var = this.b;
        switch (b) {
            case 0:
                if (q19Var.P) {
                    return ue6.a0("MilesShort", null, 2131748173, Integer.valueOf(i));
                }
                return ue6.a0("KMetersShort", null, 2131748807, Integer.valueOf(i));
            default:
                if (q19Var.P) {
                    if (i == 1) {
                        return ue6.a0("FootsShort", null, 2131750553, 250);
                    }
                    if (i > 1) {
                        i--;
                    }
                    Locale locale = Locale.US;
                    return jm9.j(i, ".");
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
    public final void e(lu7 lu7Var, int i) {
        q19 q19Var = this.b;
        try {
            q19Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        q19Var.c(true);
    }
}
