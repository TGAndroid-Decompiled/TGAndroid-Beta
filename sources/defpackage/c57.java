package defpackage;

import java.util.List;
public final class c57 implements r57, s57, ew2 {
    public final x57 a;
    public final int b;
    public final int c;

    public c57(x57 x57Var, int i, int i2) {
        this.a = x57Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void accept(Object obj) {
        jp8 jp8Var = (jp8) obj;
        x57 x57Var = this.a;
        ((e47) x57Var.a.get()).getClass();
        v57 v57Var = x57Var.n;
        if (v57Var != null) {
            v57Var.setFixedSize(this.b, this.c);
        }
    }

    @Override
    public final void b(jp8 jp8Var, b37 b37Var, List list) {
        x57 x57Var = this.a;
        jp8Var.r0(list, x57Var.f(b37Var, jp8Var, this.b), x57Var.f(b37Var, jp8Var, this.c));
    }

    @Override
    public final void f(jp8 jp8Var, b37 b37Var) {
        x57 x57Var = this.a;
        jp8Var.P(x57Var.f(b37Var, jp8Var, this.b), x57Var.f(b37Var, jp8Var, this.c));
    }
}
