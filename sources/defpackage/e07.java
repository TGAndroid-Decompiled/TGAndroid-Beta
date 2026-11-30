package defpackage;

import java.util.List;
public final class e07 implements q07, r07 {
    public final byte a;
    public final w07 b;
    public final int c;

    public e07(w07 w07Var, int i, byte b) {
        this.a = b;
        this.b = w07Var;
        this.c = i;
    }

    @Override
    public final void b(qi8 qi8Var, by6 by6Var, List list) {
        byte b = this.a;
        int i = this.c;
        w07 w07Var = this.b;
        switch (b) {
            case 1:
                qi8Var.Z(w07Var.f(by6Var, qi8Var, i), list);
                return;
            case 2:
                if (list.size() == 1) {
                    qi8Var.A0(w07Var.f(by6Var, qi8Var, i), (ju6) list.get(0));
                    return;
                } else {
                    qi8Var.r0(list, w07Var.f(by6Var, qi8Var, i), w07Var.f(by6Var, qi8Var, i + 1));
                    return;
                }
            default:
                qi8Var.Z(w07Var.f(by6Var, qi8Var, i), list);
                return;
        }
    }

    @Override
    public final void d(qi8 qi8Var, by6 by6Var) {
        byte b = this.a;
        int i = this.c;
        w07 w07Var = this.b;
        switch (b) {
            case 0:
                qi8Var.W(w07Var.f(by6Var, qi8Var, i));
                return;
            default:
                qi8Var.O(w07Var.f(by6Var, qi8Var, i));
                return;
        }
    }
}
