package defpackage;

import android.content.Context;
public final class gd5 extends sr4 {
    public final pd5 r;

    public gd5(pd5 pd5Var, Context context, int i) {
        super(context, i);
        this.r = pd5Var;
    }

    @Override
    public final void a(xd5 xd5Var) {
        super.a(xd5Var);
        this.r.t0();
    }

    @Override
    public final void b() {
        super.b();
        this.r.t0();
    }

    @Override
    public final void c(xd5 xd5Var) {
        pd5 pd5Var = this.r;
        if (xd5Var == pd5Var.Y) {
            pd5Var.Y = null;
        }
        if (xd5Var == pd5Var.Z) {
            pd5Var.Z = null;
        }
        super.c(xd5Var);
        pd5Var.t0();
    }
}
