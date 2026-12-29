package defpackage;

import java.util.List;
public final class k67 implements z67, a77, ov2 {
    public final f77 a;
    public final int b;
    public final int c;

    public k67(f77 f77Var, int i, int i2) {
        this.a = f77Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void a(sq8 sq8Var, j47 j47Var, List list) {
        f77 f77Var = this.a;
        sq8Var.r0(list, f77Var.f(j47Var, sq8Var, this.b), f77Var.f(j47Var, sq8Var, this.c));
    }

    @Override
    public final void accept(Object obj) {
        sq8 sq8Var = (sq8) obj;
        f77 f77Var = this.a;
        ((l57) f77Var.a.get()).getClass();
        d77 d77Var = f77Var.n;
        if (d77Var != null) {
            d77Var.setFixedSize(this.b, this.c);
        }
    }

    @Override
    public final void d(sq8 sq8Var, j47 j47Var) {
        f77 f77Var = this.a;
        sq8Var.P(f77Var.f(j47Var, sq8Var, this.b), f77Var.f(j47Var, sq8Var, this.c));
    }
}
