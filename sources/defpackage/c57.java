package defpackage;

import java.util.List;
public final class c57 implements r57, s57, nv2 {
    public final x57 a;
    public final int b;
    public final int c;

    public c57(x57 x57Var, int i, int i2) {
        this.a = x57Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void a(ap8 ap8Var, c37 c37Var, List list) {
        x57 x57Var = this.a;
        ap8Var.r0(list, x57Var.f(c37Var, ap8Var, this.b), x57Var.f(c37Var, ap8Var, this.c));
    }

    @Override
    public final void accept(Object obj) {
        ap8 ap8Var = (ap8) obj;
        x57 x57Var = this.a;
        ((d47) x57Var.a.get()).getClass();
        v57 v57Var = x57Var.n;
        if (v57Var != null) {
            v57Var.setFixedSize(this.b, this.c);
        }
    }

    @Override
    public final void d(ap8 ap8Var, c37 c37Var) {
        x57 x57Var = this.a;
        ap8Var.P(x57Var.f(c37Var, ap8Var, this.b), x57Var.f(c37Var, ap8Var, this.c));
    }
}
