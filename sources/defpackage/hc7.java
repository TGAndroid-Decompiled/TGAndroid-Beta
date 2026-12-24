package defpackage;

import java.util.List;
public final class hc7 implements wc7, xc7, ny2 {
    public final cd7 a;
    public final int b;
    public final int c;

    public hc7(cd7 cd7Var, int i, int i2) {
        this.a = cd7Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void a(px8 px8Var, ha7 ha7Var, List list) {
        cd7 cd7Var = this.a;
        px8Var.r0(list, cd7Var.f(ha7Var, px8Var, this.b), cd7Var.f(ha7Var, px8Var, this.c));
    }

    @Override
    public final void accept(Object obj) {
        px8 px8Var = (px8) obj;
        cd7 cd7Var = this.a;
        ((ib7) cd7Var.a.get()).getClass();
        ad7 ad7Var = cd7Var.n;
        if (ad7Var != null) {
            ad7Var.setFixedSize(this.b, this.c);
        }
    }

    @Override
    public final void g(px8 px8Var, ha7 ha7Var) {
        cd7 cd7Var = this.a;
        px8Var.P(cd7Var.f(ha7Var, px8Var, this.b), cd7Var.f(ha7Var, px8Var, this.c));
    }
}
