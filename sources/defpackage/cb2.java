package defpackage;

import android.content.Context;
public final class cb2 implements f96 {
    public final Context a;
    public final jb2 b;

    public cb2(jb2 jb2Var, Context context) {
        this.b = jb2Var;
        this.a = context;
    }

    @Override
    public final void e() {
        this.b.d0(true);
    }

    @Override
    public final void h() {
        jb2 jb2Var = this.b;
        xw5 xw5Var = new xw5(this.a, jb2Var.m0, jb2Var.Z, jb2Var.p0, jb2Var, jb2Var.a0, true, ne2.T(jb2Var.Y));
        jb2Var.q0 = xw5Var;
        xw5Var.show();
    }

    @Override
    public final void b() {
    }

    @Override
    public final void i() {
    }
}
