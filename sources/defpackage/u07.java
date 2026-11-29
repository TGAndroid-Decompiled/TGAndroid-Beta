package defpackage;

import java.util.List;
public final class u07 implements j17, k17, tu2 {
    public final p17 a;
    public final int b;
    public final int c;

    public u07(p17 p17Var, int i, int i2) {
        this.a = p17Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void accept(Object obj) {
        zi8 zi8Var = (zi8) obj;
        p17 p17Var = this.a;
        ((vz6) p17Var.a.get()).getClass();
        n17 n17Var = p17Var.n;
        if (n17Var != null) {
            n17Var.setFixedSize(this.b, this.c);
        }
    }

    @Override
    public final void b(zi8 zi8Var, uy6 uy6Var, List list) {
        p17 p17Var = this.a;
        zi8Var.r0(list, p17Var.f(uy6Var, zi8Var, this.b), p17Var.f(uy6Var, zi8Var, this.c));
    }

    @Override
    public final void f(zi8 zi8Var, uy6 uy6Var) {
        p17 p17Var = this.a;
        zi8Var.P(p17Var.f(uy6Var, zi8Var, this.b), p17Var.f(uy6Var, zi8Var, this.c));
    }
}
