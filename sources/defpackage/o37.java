package defpackage;

import java.util.List;
public final class o37 implements a47, b47 {
    public final byte a;
    public final g47 b;
    public final int c;

    public o37(g47 g47Var, int i, byte b) {
        this.a = b;
        this.b = g47Var;
        this.c = i;
    }

    @Override
    public final void c(in8 in8Var, l17 l17Var) {
        byte b = this.a;
        int i = this.c;
        g47 g47Var = this.b;
        switch (b) {
            case 0:
                in8Var.W(g47Var.f(l17Var, in8Var, i));
                return;
            default:
                in8Var.O(g47Var.f(l17Var, in8Var, i));
                return;
        }
    }

    @Override
    public final void d(in8 in8Var, l17 l17Var, List list) {
        byte b = this.a;
        int i = this.c;
        g47 g47Var = this.b;
        switch (b) {
            case 1:
                in8Var.Z(g47Var.f(l17Var, in8Var, i), list);
                return;
            case 2:
                if (list.size() == 1) {
                    in8Var.A0(g47Var.f(l17Var, in8Var, i), (tx6) list.get(0));
                    return;
                } else {
                    in8Var.r0(list, g47Var.f(l17Var, in8Var, i), g47Var.f(l17Var, in8Var, i + 1));
                    return;
                }
            default:
                in8Var.Z(g47Var.f(l17Var, in8Var, i), list);
                return;
        }
    }
}
