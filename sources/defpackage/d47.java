package defpackage;

import java.util.List;
public final class d47 implements s47, t47, sv2 {
    public final y47 a;
    public final int b;
    public final int c;

    public d47(y47 y47Var, int i, int i2) {
        this.a = y47Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void accept(Object obj) {
        fo8 fo8Var = (fo8) obj;
        y47 y47Var = this.a;
        ((e37) y47Var.a.get()).getClass();
        w47 w47Var = y47Var.n;
        if (w47Var != null) {
            w47Var.setFixedSize(this.b, this.c);
        }
    }

    @Override
    public final void b(fo8 fo8Var, d27 d27Var, List list) {
        y47 y47Var = this.a;
        fo8Var.r0(list, y47Var.f(d27Var, fo8Var, this.b), y47Var.f(d27Var, fo8Var, this.c));
    }

    @Override
    public final void f(fo8 fo8Var, d27 d27Var) {
        y47 y47Var = this.a;
        fo8Var.P(y47Var.f(d27Var, fo8Var, this.b), y47Var.f(d27Var, fo8Var, this.c));
    }
}
