package defpackage;

import java.util.Locale;
public final class g79 implements yz7, a08 {
    public final byte a;
    public final i79 b;

    public g79(i79 i79Var, byte b) {
        this.a = b;
        this.b = i79Var;
    }

    @Override
    public final String b(int i) {
        byte b = this.a;
        i79 i79Var = this.b;
        switch (b) {
            case 0:
                if (i79Var.S) {
                    return fj6.a0("MilesShort", null, 2131748028, Integer.valueOf(i));
                }
                return fj6.a0("KMetersShort", null, 2131748703, Integer.valueOf(i));
            default:
                if (i79Var.S) {
                    if (i == 1) {
                        return fj6.a0("FootsShort", null, 2131750519, 250);
                    }
                    if (i > 1) {
                        i--;
                    }
                    Locale locale = Locale.US;
                    return mob.j(i, ".");
                } else if (i == 1) {
                    return fj6.a0("MetersShort", null, 2131748043, 50);
                } else {
                    if (i > 1) {
                        i--;
                    }
                    return fj6.a0("MetersShort", null, 2131748043, Integer.valueOf(i * 100));
                }
        }
    }

    @Override
    public final void f(c08 c08Var, int i) {
        i79 i79Var = this.b;
        try {
            i79Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        i79Var.c(true);
    }
}
