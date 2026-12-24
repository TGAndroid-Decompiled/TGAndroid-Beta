package defpackage;

import java.util.List;
public final class g67 implements w67, x67, cw2 {
    public final c77 a;
    public final int b;
    public final int c;

    public g67(c77 c77Var, int i, int i2) {
        this.a = c77Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void accept(Object obj) {
        br8 br8Var = (br8) obj;
        c77 c77Var = this.a;
        ((i57) c77Var.a.get()).getClass();
        a77 a77Var = c77Var.n;
        if (a77Var != null) {
            a77Var.setFixedSize(this.b, this.c);
        }
    }

    @Override
    public final void b(br8 br8Var, g47 g47Var, List list) {
        c77 c77Var = this.a;
        br8Var.r0(list, c77Var.f(g47Var, br8Var, this.b), c77Var.f(g47Var, br8Var, this.c));
    }

    @Override
    public final void g(br8 br8Var, g47 g47Var) {
        c77 c77Var = this.a;
        br8Var.P(c77Var.f(g47Var, br8Var, this.b), c77Var.f(g47Var, br8Var, this.c));
    }
}
