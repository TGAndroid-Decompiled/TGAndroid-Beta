package defpackage;

import java.util.Locale;
public final class f29 implements av7, cv7 {
    public final byte a;
    public final k29 b;

    public f29(k29 k29Var, byte b) {
        this.a = b;
        this.b = k29Var;
    }

    @Override
    public final String c(int i) {
        byte b = this.a;
        k29 k29Var = this.b;
        switch (b) {
            case 0:
                if (k29Var.P) {
                    return of6.a0("MilesShort", null, 2131748170, Integer.valueOf(i));
                }
                return of6.a0("KMetersShort", null, 2131748807, Integer.valueOf(i));
            default:
                if (k29Var.P) {
                    if (i == 1) {
                        return of6.a0("FootsShort", null, 2131750553, 250);
                    }
                    if (i > 1) {
                        i--;
                    }
                    Locale locale = Locale.US;
                    return cn9.k(i, ".");
                } else if (i == 1) {
                    return of6.a0("MetersShort", null, 2131748185, 50);
                } else {
                    if (i > 1) {
                        i--;
                    }
                    return of6.a0("MetersShort", null, 2131748185, Integer.valueOf(i * 100));
                }
        }
    }

    @Override
    public final void e(ev7 ev7Var, int i) {
        k29 k29Var = this.b;
        try {
            k29Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        k29Var.c(true);
    }
}
