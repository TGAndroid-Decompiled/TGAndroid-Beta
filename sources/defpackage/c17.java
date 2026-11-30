package defpackage;

import java.util.List;
public final class c17 implements r17, s17, xt2 {
    public final x17 a;
    public final int b;
    public final int c;

    public c17(x17 x17Var, int i, int i2) {
        this.a = x17Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void accept(Object obj) {
        yj8 yj8Var = (yj8) obj;
        x17 x17Var = this.a;
        ((d07) x17Var.a.get()).getClass();
        v17 v17Var = x17Var.n;
        if (v17Var != null) {
            v17Var.setFixedSize(this.b, this.c);
        }
    }

    @Override
    public final void c(yj8 yj8Var, cz6 cz6Var, List list) {
        x17 x17Var = this.a;
        yj8Var.r0(list, x17Var.f(cz6Var, yj8Var, this.b), x17Var.f(cz6Var, yj8Var, this.c));
    }

    @Override
    public final void e(yj8 yj8Var, cz6 cz6Var) {
        x17 x17Var = this.a;
        yj8Var.P(x17Var.f(cz6Var, yj8Var, this.b), x17Var.f(cz6Var, yj8Var, this.c));
    }
}
