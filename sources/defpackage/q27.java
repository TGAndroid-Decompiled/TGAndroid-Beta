package defpackage;

import java.util.List;
public final class q27 implements c37, d37 {
    public final byte a;
    public final i37 b;
    public final int c;

    public q27(i37 i37Var, int i, byte b) {
        this.a = b;
        this.b = i37Var;
        this.c = i;
    }

    @Override
    public final void a(yl8 yl8Var, l07 l07Var, List list) {
        byte b = this.a;
        int i = this.c;
        i37 i37Var = this.b;
        switch (b) {
            case 1:
                yl8Var.Z(i37Var.f(l07Var, yl8Var, i), list);
                return;
            case 2:
                if (list.size() == 1) {
                    yl8Var.A0(i37Var.f(l07Var, yl8Var, i), (ww6) list.get(0));
                    return;
                } else {
                    yl8Var.r0(list, i37Var.f(l07Var, yl8Var, i), i37Var.f(l07Var, yl8Var, i + 1));
                    return;
                }
            default:
                yl8Var.Z(i37Var.f(l07Var, yl8Var, i), list);
                return;
        }
    }

    @Override
    public final void g(yl8 yl8Var, l07 l07Var) {
        byte b = this.a;
        int i = this.c;
        i37 i37Var = this.b;
        switch (b) {
            case 0:
                yl8Var.W(i37Var.f(l07Var, yl8Var, i));
                return;
            default:
                yl8Var.O(i37Var.f(l07Var, yl8Var, i));
                return;
        }
    }
}
