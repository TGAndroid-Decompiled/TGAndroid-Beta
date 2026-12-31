package defpackage;

import java.util.List;
public final class n27 implements c37, d37, zt2 {
    public final i37 a;
    public final int b;
    public final int c;

    public n27(i37 i37Var, int i, int i2) {
        this.a = i37Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void a(yl8 yl8Var, l07 l07Var, List list) {
        i37 i37Var = this.a;
        yl8Var.r0(list, i37Var.f(l07Var, yl8Var, this.b), i37Var.f(l07Var, yl8Var, this.c));
    }

    @Override
    public final void accept(Object obj) {
        yl8 yl8Var = (yl8) obj;
        i37 i37Var = this.a;
        ((n17) i37Var.a.get()).getClass();
        g37 g37Var = i37Var.n;
        if (g37Var != null) {
            g37Var.setFixedSize(this.b, this.c);
        }
    }

    @Override
    public final void g(yl8 yl8Var, l07 l07Var) {
        i37 i37Var = this.a;
        yl8Var.P(i37Var.f(l07Var, yl8Var, this.b), i37Var.f(l07Var, yl8Var, this.c));
    }
}
