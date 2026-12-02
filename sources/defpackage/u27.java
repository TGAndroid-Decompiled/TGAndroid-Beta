package defpackage;

import java.util.List;
public final class u27 implements j37, k37, kv2 {
    public final p37 a;
    public final int b;
    public final int c;

    public u27(p37 p37Var, int i, int i2) {
        this.a = p37Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void accept(Object obj) {
        ul8 ul8Var = (ul8) obj;
        p37 p37Var = this.a;
        ((v17) p37Var.a.get()).getClass();
        n37 n37Var = p37Var.n;
        if (n37Var != null) {
            n37Var.setFixedSize(this.b, this.c);
        }
    }

    @Override
    public final void c(ul8 ul8Var, u07 u07Var, List list) {
        p37 p37Var = this.a;
        ul8Var.r0(list, p37Var.f(u07Var, ul8Var, this.b), p37Var.f(u07Var, ul8Var, this.c));
    }

    @Override
    public final void e(ul8 ul8Var, u07 u07Var) {
        p37 p37Var = this.a;
        ul8Var.P(p37Var.f(u07Var, ul8Var, this.b), p37Var.f(u07Var, ul8Var, this.c));
    }
}
