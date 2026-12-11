package defpackage;

import java.util.List;
public final class g47 implements s47, t47 {
    public final byte a;
    public final y47 b;
    public final int c;

    public g47(y47 y47Var, int i, byte b) {
        this.a = b;
        this.b = y47Var;
        this.c = i;
    }

    @Override
    public final void b(fo8 fo8Var, d27 d27Var, List list) {
        byte b = this.a;
        int i = this.c;
        y47 y47Var = this.b;
        switch (b) {
            case 1:
                fo8Var.Z(y47Var.f(d27Var, fo8Var, i), list);
                return;
            case 2:
                if (list.size() == 1) {
                    fo8Var.A0(y47Var.f(d27Var, fo8Var, i), (my6) list.get(0));
                    return;
                } else {
                    fo8Var.r0(list, y47Var.f(d27Var, fo8Var, i), y47Var.f(d27Var, fo8Var, i + 1));
                    return;
                }
            default:
                fo8Var.Z(y47Var.f(d27Var, fo8Var, i), list);
                return;
        }
    }

    @Override
    public final void f(fo8 fo8Var, d27 d27Var) {
        byte b = this.a;
        int i = this.c;
        y47 y47Var = this.b;
        switch (b) {
            case 0:
                fo8Var.W(y47Var.f(d27Var, fo8Var, i));
                return;
            default:
                fo8Var.O(y47Var.f(d27Var, fo8Var, i));
                return;
        }
    }
}
