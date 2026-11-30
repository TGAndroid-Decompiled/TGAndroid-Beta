package defpackage;

import java.util.List;
public final class b07 implements q07, r07, xt2 {
    public final w07 a;
    public final int b;
    public final int c;

    public b07(w07 w07Var, int i, int i2) {
        this.a = w07Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void accept(Object obj) {
        qi8 qi8Var = (qi8) obj;
        w07 w07Var = this.a;
        ((cz6) w07Var.a.get()).getClass();
        u07 u07Var = w07Var.n;
        if (u07Var != null) {
            u07Var.setFixedSize(this.b, this.c);
        }
    }

    @Override
    public final void b(qi8 qi8Var, by6 by6Var, List list) {
        w07 w07Var = this.a;
        qi8Var.r0(list, w07Var.f(by6Var, qi8Var, this.b), w07Var.f(by6Var, qi8Var, this.c));
    }

    @Override
    public final void d(qi8 qi8Var, by6 by6Var) {
        w07 w07Var = this.a;
        qi8Var.P(w07Var.f(by6Var, qi8Var, this.b), w07Var.f(by6Var, qi8Var, this.c));
    }
}
