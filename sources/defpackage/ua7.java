package defpackage;

import java.util.List;
public final class ua7 implements jb7, kb7, kx2 {
    public final pb7 a;
    public final int b;
    public final int c;

    public ua7(pb7 pb7Var, int i, int i2) {
        this.a = pb7Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void a(cw8 cw8Var, v87 v87Var, List list) {
        pb7 pb7Var = this.a;
        cw8Var.r0(list, pb7Var.f(v87Var, cw8Var, this.b), pb7Var.f(v87Var, cw8Var, this.c));
    }

    @Override
    public final void accept(Object obj) {
        cw8 cw8Var = (cw8) obj;
        pb7 pb7Var = this.a;
        ((w97) pb7Var.a.get()).getClass();
        nb7 nb7Var = pb7Var.n;
        if (nb7Var != null) {
            nb7Var.setFixedSize(this.b, this.c);
        }
    }

    @Override
    public final void g(cw8 cw8Var, v87 v87Var) {
        pb7 pb7Var = this.a;
        cw8Var.P(pb7Var.f(v87Var, cw8Var, this.b), pb7Var.f(v87Var, cw8Var, this.c));
    }
}
