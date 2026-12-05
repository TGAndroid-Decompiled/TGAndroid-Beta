package defpackage;

import android.content.Context;
public final class cb2 implements q96 {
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
    public final void f() {
        jb2 jb2Var = this.b;
        gx5 gx5Var = new gx5(this.a, jb2Var.m0, jb2Var.Z, jb2Var.p0, jb2Var, jb2Var.a0, true, ne2.T(jb2Var.Y));
        jb2Var.q0 = gx5Var;
        gx5Var.show();
    }

    @Override
    public final void a() {
    }

    @Override
    public final void h() {
    }
}
