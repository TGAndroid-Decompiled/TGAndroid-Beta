package defpackage;

import java.util.List;
public final class b27 implements q27, r27, ru2 {
    public final w27 a;
    public final int b;
    public final int c;

    public b27(w27 w27Var, int i, int i2) {
        this.a = w27Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void accept(Object obj) {
        cl8 cl8Var = (cl8) obj;
        w27 w27Var = this.a;
        ((c17) w27Var.a.get()).getClass();
        u27 u27Var = w27Var.n;
        if (u27Var != null) {
            u27Var.setFixedSize(this.b, this.c);
        }
    }

    @Override
    public final void b(cl8 cl8Var, b07 b07Var, List list) {
        w27 w27Var = this.a;
        cl8Var.r0(list, w27Var.f(b07Var, cl8Var, this.b), w27Var.f(b07Var, cl8Var, this.c));
    }

    @Override
    public final void f(cl8 cl8Var, b07 b07Var) {
        w27 w27Var = this.a;
        cl8Var.P(w27Var.f(b07Var, cl8Var, this.b), w27Var.f(b07Var, cl8Var, this.c));
    }
}
