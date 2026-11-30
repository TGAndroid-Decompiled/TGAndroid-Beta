package defpackage;

import android.content.Context;
public final class u92 implements k66 {
    public final Context a;
    public final ba2 b;

    public u92(ba2 ba2Var, Context context) {
        this.b = ba2Var;
        this.a = context;
    }

    @Override
    public final void d() {
        this.b.b0(true);
    }

    @Override
    public final void f() {
        ba2 ba2Var = this.b;
        bu5 bu5Var = new bu5(this.a, ba2Var.m0, ba2Var.Z, ba2Var.p0, ba2Var, ba2Var.a0, true, fd2.T(ba2Var.Y));
        ba2Var.q0 = bu5Var;
        bu5Var.show();
    }

    @Override
    public final void b() {
    }

    @Override
    public final void g() {
    }
}
