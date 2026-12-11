package defpackage;

import android.content.Context;
public final class kb2 implements ab6 {
    public final Context a;
    public final rb2 b;

    public kb2(rb2 rb2Var, Context context) {
        this.b = rb2Var;
        this.a = context;
    }

    @Override
    public final void e() {
        this.b.e0(true);
    }

    @Override
    public final void f() {
        rb2 rb2Var = this.b;
        ny5 ny5Var = new ny5(this.a, rb2Var.m0, rb2Var.Z, rb2Var.p0, rb2Var, rb2Var.a0, true, ve2.T(rb2Var.Y));
        rb2Var.q0 = ny5Var;
        ny5Var.show();
    }

    @Override
    public final void a() {
    }

    @Override
    public final void h() {
    }
}
