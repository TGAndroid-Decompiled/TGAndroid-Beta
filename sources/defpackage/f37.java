package defpackage;

import java.util.List;
public final class f37 implements u37, v37, kv2 {
    public final a47 a;
    public final int b;
    public final int c;

    public f37(a47 a47Var, int i, int i2) {
        this.a = a47Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void accept(Object obj) {
        bn8 bn8Var = (bn8) obj;
        a47 a47Var = this.a;
        ((g27) a47Var.a.get()).getClass();
        y37 y37Var = a47Var.n;
        if (y37Var != null) {
            y37Var.setFixedSize(this.b, this.c);
        }
    }

    @Override
    public final void c(bn8 bn8Var, f17 f17Var, List list) {
        a47 a47Var = this.a;
        bn8Var.r0(list, a47Var.f(f17Var, bn8Var, this.b), a47Var.f(f17Var, bn8Var, this.c));
    }

    @Override
    public final void d(bn8 bn8Var, f17 f17Var) {
        a47 a47Var = this.a;
        bn8Var.P(a47Var.f(f17Var, bn8Var, this.b), a47Var.f(f17Var, bn8Var, this.c));
    }
}
