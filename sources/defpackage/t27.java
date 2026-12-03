package defpackage;

import java.util.List;
public final class t27 implements i37, j37, kv2 {
    public final o37 a;
    public final int b;
    public final int c;

    public t27(o37 o37Var, int i, int i2) {
        this.a = o37Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void accept(Object obj) {
        tl8 tl8Var = (tl8) obj;
        o37 o37Var = this.a;
        ((u17) o37Var.a.get()).getClass();
        m37 m37Var = o37Var.n;
        if (m37Var != null) {
            m37Var.setFixedSize(this.b, this.c);
        }
    }

    @Override
    public final void c(tl8 tl8Var, t07 t07Var, List list) {
        o37 o37Var = this.a;
        tl8Var.r0(list, o37Var.f(t07Var, tl8Var, this.b), o37Var.f(t07Var, tl8Var, this.c));
    }

    @Override
    public final void e(tl8 tl8Var, t07 t07Var) {
        o37 o37Var = this.a;
        tl8Var.P(o37Var.f(t07Var, tl8Var, this.b), o37Var.f(t07Var, tl8Var, this.c));
    }
}
