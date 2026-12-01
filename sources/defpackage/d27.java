package defpackage;

import java.util.List;
public final class d27 implements p27, q27 {
    public final byte a;
    public final v27 b;
    public final int c;

    public d27(v27 v27Var, int i, byte b) {
        this.a = b;
        this.b = v27Var;
        this.c = i;
    }

    @Override
    public final void b(al8 al8Var, a07 a07Var, List list) {
        byte b = this.a;
        int i = this.c;
        v27 v27Var = this.b;
        switch (b) {
            case 1:
                al8Var.Z(v27Var.f(a07Var, al8Var, i), list);
                return;
            case 2:
                if (list.size() == 1) {
                    al8Var.A0(v27Var.f(a07Var, al8Var, i), (iw6) list.get(0));
                    return;
                } else {
                    al8Var.r0(list, v27Var.f(a07Var, al8Var, i), v27Var.f(a07Var, al8Var, i + 1));
                    return;
                }
            default:
                al8Var.Z(v27Var.f(a07Var, al8Var, i), list);
                return;
        }
    }

    @Override
    public final void f(al8 al8Var, a07 a07Var) {
        byte b = this.a;
        int i = this.c;
        v27 v27Var = this.b;
        switch (b) {
            case 0:
                al8Var.W(v27Var.f(a07Var, al8Var, i));
                return;
            default:
                al8Var.O(v27Var.f(a07Var, al8Var, i));
                return;
        }
    }
}
