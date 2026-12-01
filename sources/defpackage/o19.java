package defpackage;

import java.util.Locale;
public final class o19 implements ku7, mu7 {
    public final byte a;
    public final t19 b;

    public o19(t19 t19Var, byte b) {
        this.a = b;
        this.b = t19Var;
    }

    @Override
    public final String c(int i) {
        byte b = this.a;
        t19 t19Var = this.b;
        switch (b) {
            case 0:
                if (t19Var.P) {
                    return ve6.a0("MilesShort", null, 2131748173, Integer.valueOf(i));
                }
                return ve6.a0("KMetersShort", null, 2131748807, Integer.valueOf(i));
            default:
                if (t19Var.P) {
                    if (i == 1) {
                        return ve6.a0("FootsShort", null, 2131750553, 250);
                    }
                    if (i > 1) {
                        i--;
                    }
                    Locale locale = Locale.US;
                    return mm9.j(i, ".");
                } else if (i == 1) {
                    return ve6.a0("MetersShort", null, 2131748188, 50);
                } else {
                    if (i > 1) {
                        i--;
                    }
                    return ve6.a0("MetersShort", null, 2131748188, Integer.valueOf(i * 100));
                }
        }
    }

    @Override
    public final void e(ou7 ou7Var, int i) {
        t19 t19Var = this.b;
        try {
            t19Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        t19Var.c(true);
    }
}
