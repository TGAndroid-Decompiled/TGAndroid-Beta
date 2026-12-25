package defpackage;

import java.util.List;
public final class sb7 implements hc7, ic7, ly2 {
    public final nc7 a;
    public final int b;
    public final int c;

    public sb7(nc7 nc7Var, int i, int i2) {
        this.a = nc7Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void a(pw8 pw8Var, s97 s97Var, List list) {
        nc7 nc7Var = this.a;
        pw8Var.r0(list, nc7Var.f(s97Var, pw8Var, this.b), nc7Var.f(s97Var, pw8Var, this.c));
    }

    @Override
    public final void accept(Object obj) {
        pw8 pw8Var = (pw8) obj;
        nc7 nc7Var = this.a;
        ((ta7) nc7Var.a.get()).getClass();
        lc7 lc7Var = nc7Var.n;
        if (lc7Var != null) {
            lc7Var.setFixedSize(this.b, this.c);
        }
    }

    @Override
    public final void f(pw8 pw8Var, s97 s97Var) {
        nc7 nc7Var = this.a;
        pw8Var.P(nc7Var.f(s97Var, pw8Var, this.b), nc7Var.f(s97Var, pw8Var, this.c));
    }
}
