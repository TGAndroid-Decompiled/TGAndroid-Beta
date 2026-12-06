package defpackage;

import java.util.List;
public final class l37 implements a47, b47, ov2 {
    public final g47 a;
    public final int b;
    public final int c;

    public l37(g47 g47Var, int i, int i2) {
        this.a = g47Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void accept(Object obj) {
        in8 in8Var = (in8) obj;
        g47 g47Var = this.a;
        ((m27) g47Var.a.get()).getClass();
        e47 e47Var = g47Var.n;
        if (e47Var != null) {
            e47Var.setFixedSize(this.b, this.c);
        }
    }

    @Override
    public final void c(in8 in8Var, l17 l17Var) {
        g47 g47Var = this.a;
        in8Var.P(g47Var.f(l17Var, in8Var, this.b), g47Var.f(l17Var, in8Var, this.c));
    }

    @Override
    public final void d(in8 in8Var, l17 l17Var, List list) {
        g47 g47Var = this.a;
        in8Var.r0(list, g47Var.f(l17Var, in8Var, this.b), g47Var.f(l17Var, in8Var, this.c));
    }
}
