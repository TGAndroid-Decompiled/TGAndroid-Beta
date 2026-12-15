package defpackage;

import java.util.List;
public final class f57 implements r57, s57 {
    public final byte a;
    public final x57 b;
    public final int c;

    public f57(x57 x57Var, int i, byte b) {
        this.a = b;
        this.b = x57Var;
        this.c = i;
    }

    @Override
    public final void b(jp8 jp8Var, b37 b37Var, List list) {
        byte b = this.a;
        int i = this.c;
        x57 x57Var = this.b;
        switch (b) {
            case 1:
                jp8Var.Z(x57Var.f(b37Var, jp8Var, i), list);
                return;
            case 2:
                if (list.size() == 1) {
                    jp8Var.A0(x57Var.f(b37Var, jp8Var, i), (lz6) list.get(0));
                    return;
                } else {
                    jp8Var.r0(list, x57Var.f(b37Var, jp8Var, i), x57Var.f(b37Var, jp8Var, i + 1));
                    return;
                }
            default:
                jp8Var.Z(x57Var.f(b37Var, jp8Var, i), list);
                return;
        }
    }

    @Override
    public final void f(jp8 jp8Var, b37 b37Var) {
        byte b = this.a;
        int i = this.c;
        x57 x57Var = this.b;
        switch (b) {
            case 0:
                jp8Var.W(x57Var.f(b37Var, jp8Var, i));
                return;
            default:
                jp8Var.O(x57Var.f(b37Var, jp8Var, i));
                return;
        }
    }
}
