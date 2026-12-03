package defpackage;

import java.util.List;
public final class v27 implements k37, l37, lv2 {
    public final q37 a;
    public final int b;
    public final int c;

    public v27(q37 q37Var, int i, int i2) {
        this.a = q37Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void accept(Object obj) {
        ul8 ul8Var = (ul8) obj;
        q37 q37Var = this.a;
        ((w17) q37Var.a.get()).getClass();
        o37 o37Var = q37Var.n;
        if (o37Var != null) {
            o37Var.setFixedSize(this.b, this.c);
        }
    }

    @Override
    public final void c(ul8 ul8Var, u07 u07Var, List list) {
        q37 q37Var = this.a;
        ul8Var.r0(list, q37Var.f(u07Var, ul8Var, this.b), q37Var.f(u07Var, ul8Var, this.c));
    }

    @Override
    public final void e(ul8 ul8Var, u07 u07Var) {
        q37 q37Var = this.a;
        ul8Var.P(q37Var.f(u07Var, ul8Var, this.b), q37Var.f(u07Var, ul8Var, this.c));
    }
}
