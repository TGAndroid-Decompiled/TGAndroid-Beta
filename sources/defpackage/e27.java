package defpackage;

import java.util.List;
public final class e27 implements q27, r27 {
    public final byte a;
    public final w27 b;
    public final int c;

    public e27(w27 w27Var, int i, byte b) {
        this.a = b;
        this.b = w27Var;
        this.c = i;
    }

    @Override
    public final void b(cl8 cl8Var, b07 b07Var, List list) {
        byte b = this.a;
        int i = this.c;
        w27 w27Var = this.b;
        switch (b) {
            case 1:
                cl8Var.Z(w27Var.f(b07Var, cl8Var, i), list);
                return;
            case 2:
                if (list.size() == 1) {
                    cl8Var.A0(w27Var.f(b07Var, cl8Var, i), (jw6) list.get(0));
                    return;
                } else {
                    cl8Var.r0(list, w27Var.f(b07Var, cl8Var, i), w27Var.f(b07Var, cl8Var, i + 1));
                    return;
                }
            default:
                cl8Var.Z(w27Var.f(b07Var, cl8Var, i), list);
                return;
        }
    }

    @Override
    public final void f(cl8 cl8Var, b07 b07Var) {
        byte b = this.a;
        int i = this.c;
        w27 w27Var = this.b;
        switch (b) {
            case 0:
                cl8Var.W(w27Var.f(b07Var, cl8Var, i));
                return;
            default:
                cl8Var.O(w27Var.f(b07Var, cl8Var, i));
                return;
        }
    }
}
