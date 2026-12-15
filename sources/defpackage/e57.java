package defpackage;

import java.util.List;
public final class e57 implements t57, u57, ew2 {
    public final z57 a;
    public final int b;
    public final int c;

    public e57(z57 z57Var, int i, int i2) {
        this.a = z57Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void accept(Object obj) {
        lp8 lp8Var = (lp8) obj;
        z57 z57Var = this.a;
        ((g47) z57Var.a.get()).getClass();
        x57 x57Var = z57Var.n;
        if (x57Var != null) {
            x57Var.setFixedSize(this.b, this.c);
        }
    }

    @Override
    public final void b(lp8 lp8Var, d37 d37Var, List list) {
        z57 z57Var = this.a;
        lp8Var.r0(list, z57Var.f(d37Var, lp8Var, this.b), z57Var.f(d37Var, lp8Var, this.c));
    }

    @Override
    public final void f(lp8 lp8Var, d37 d37Var) {
        z57 z57Var = this.a;
        lp8Var.P(z57Var.f(d37Var, lp8Var, this.b), z57Var.f(d37Var, lp8Var, this.c));
    }
}
