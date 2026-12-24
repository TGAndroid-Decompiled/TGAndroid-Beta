package defpackage;

import java.util.List;
public final class k67 implements w67, x67 {
    public final byte a;
    public final c77 b;
    public final int c;

    public k67(c77 c77Var, int i, byte b) {
        this.a = b;
        this.b = c77Var;
        this.c = i;
    }

    @Override
    public final void b(br8 br8Var, g47 g47Var, List list) {
        byte b = this.a;
        int i = this.c;
        c77 c77Var = this.b;
        switch (b) {
            case 1:
                br8Var.Z(c77Var.f(g47Var, br8Var, i), list);
                return;
            case 2:
                if (list.size() == 1) {
                    br8Var.A0(c77Var.f(g47Var, br8Var, i), (p07) list.get(0));
                    return;
                } else {
                    br8Var.r0(list, c77Var.f(g47Var, br8Var, i), c77Var.f(g47Var, br8Var, i + 1));
                    return;
                }
            default:
                br8Var.Z(c77Var.f(g47Var, br8Var, i), list);
                return;
        }
    }

    @Override
    public final void g(br8 br8Var, g47 g47Var) {
        byte b = this.a;
        int i = this.c;
        c77 c77Var = this.b;
        switch (b) {
            case 0:
                br8Var.W(c77Var.f(g47Var, br8Var, i));
                return;
            default:
                br8Var.O(c77Var.f(g47Var, br8Var, i));
                return;
        }
    }
}
