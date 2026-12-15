package defpackage;

import java.util.Locale;
public final class e69 implements ny7, py7 {
    public final byte a;
    public final j69 b;

    public e69(j69 j69Var, byte b) {
        this.a = b;
        this.b = j69Var;
    }

    @Override
    public final String c(int i) {
        byte b = this.a;
        j69 j69Var = this.b;
        switch (b) {
            case 0:
                if (j69Var.P) {
                    return ki6.a0("MilesShort", null, 2131748138, Integer.valueOf(i));
                }
                return ki6.a0("KMetersShort", null, 2131748782, Integer.valueOf(i));
            default:
                if (j69Var.P) {
                    if (i == 1) {
                        return ki6.a0("FootsShort", null, 2131750555, 250);
                    }
                    if (i > 1) {
                        i--;
                    }
                    Locale locale = Locale.US;
                    return ss9.j(i, ".");
                } else if (i == 1) {
                    return ki6.a0("MetersShort", null, 2131748153, 50);
                } else {
                    if (i > 1) {
                        i--;
                    }
                    return ki6.a0("MetersShort", null, 2131748153, Integer.valueOf(i * 100));
                }
        }
    }

    @Override
    public final void k(ry7 ry7Var, int i) {
        j69 j69Var = this.b;
        try {
            j69Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        j69Var.c(true);
    }
}
