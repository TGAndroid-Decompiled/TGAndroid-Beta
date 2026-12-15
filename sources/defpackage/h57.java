package defpackage;

import java.util.List;
public final class h57 implements t57, u57 {
    public final byte a;
    public final z57 b;
    public final int c;

    public h57(z57 z57Var, int i, byte b) {
        this.a = b;
        this.b = z57Var;
        this.c = i;
    }

    @Override
    public final void b(lp8 lp8Var, d37 d37Var, List list) {
        byte b = this.a;
        int i = this.c;
        z57 z57Var = this.b;
        switch (b) {
            case 1:
                lp8Var.Z(z57Var.f(d37Var, lp8Var, i), list);
                return;
            case 2:
                if (list.size() == 1) {
                    lp8Var.A0(z57Var.f(d37Var, lp8Var, i), (nz6) list.get(0));
                    return;
                } else {
                    lp8Var.r0(list, z57Var.f(d37Var, lp8Var, i), z57Var.f(d37Var, lp8Var, i + 1));
                    return;
                }
            default:
                lp8Var.Z(z57Var.f(d37Var, lp8Var, i), list);
                return;
        }
    }

    @Override
    public final void f(lp8 lp8Var, d37 d37Var) {
        byte b = this.a;
        int i = this.c;
        z57 z57Var = this.b;
        switch (b) {
            case 0:
                lp8Var.W(z57Var.f(d37Var, lp8Var, i));
                return;
            default:
                lp8Var.O(z57Var.f(d37Var, lp8Var, i));
                return;
        }
    }
}
