package defpackage;

import java.util.List;
public final class a27 implements p27, q27, ru2 {
    public final v27 a;
    public final int b;
    public final int c;

    public a27(v27 v27Var, int i, int i2) {
        this.a = v27Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void accept(Object obj) {
        al8 al8Var = (al8) obj;
        v27 v27Var = this.a;
        ((b17) v27Var.a.get()).getClass();
        t27 t27Var = v27Var.n;
        if (t27Var != null) {
            t27Var.setFixedSize(this.b, this.c);
        }
    }

    @Override
    public final void b(al8 al8Var, a07 a07Var, List list) {
        v27 v27Var = this.a;
        al8Var.r0(list, v27Var.f(a07Var, al8Var, this.b), v27Var.f(a07Var, al8Var, this.c));
    }

    @Override
    public final void f(al8 al8Var, a07 a07Var) {
        v27 v27Var = this.a;
        al8Var.P(v27Var.f(a07Var, al8Var, this.b), v27Var.f(a07Var, al8Var, this.c));
    }
}
