package defpackage;

import android.content.Context;
public final class nb2 implements wb6 {
    public final Context a;
    public final ub2 b;

    public nb2(ub2 ub2Var, Context context) {
        this.b = ub2Var;
        this.a = context;
    }

    @Override
    public final void e() {
        this.b.e0(true);
    }

    @Override
    public final void g() {
        ub2 ub2Var = this.b;
        jz5 jz5Var = new jz5(this.a, ub2Var.m0, ub2Var.Z, ub2Var.p0, ub2Var, ub2Var.a0, true, bf2.T(ub2Var.Y));
        ub2Var.q0 = jz5Var;
        jz5Var.show();
    }

    @Override
    public final void a() {
    }

    @Override
    public final void h() {
    }
}
