package defpackage;

import java.util.List;
public final class p47 implements e57, f57, uv2 {
    public final k57 a;
    public final int b;
    public final int c;

    public p47(k57 k57Var, int i, int i2) {
        this.a = k57Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void accept(Object obj) {
        po8 po8Var = (po8) obj;
        k57 k57Var = this.a;
        ((q37) k57Var.a.get()).getClass();
        i57 i57Var = k57Var.n;
        if (i57Var != null) {
            i57Var.setFixedSize(this.b, this.c);
        }
    }

    @Override
    public final void b(po8 po8Var, p27 p27Var, List list) {
        k57 k57Var = this.a;
        po8Var.r0(list, k57Var.f(p27Var, po8Var, this.b), k57Var.f(p27Var, po8Var, this.c));
    }

    @Override
    public final void f(po8 po8Var, p27 p27Var) {
        k57 k57Var = this.a;
        po8Var.P(k57Var.f(p27Var, po8Var, this.b), k57Var.f(p27Var, po8Var, this.c));
    }
}
