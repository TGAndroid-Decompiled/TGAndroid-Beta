package defpackage;

import android.content.Context;
public final class db2 implements g96 {
    public final Context a;
    public final kb2 b;

    public db2(kb2 kb2Var, Context context) {
        this.b = kb2Var;
        this.a = context;
    }

    @Override
    public final void e() {
        this.b.d0(true);
    }

    @Override
    public final void h() {
        kb2 kb2Var = this.b;
        yw5 yw5Var = new yw5(this.a, kb2Var.m0, kb2Var.Z, kb2Var.p0, kb2Var, kb2Var.a0, true, oe2.T(kb2Var.Y));
        kb2Var.q0 = yw5Var;
        yw5Var.show();
    }

    @Override
    public final void b() {
    }

    @Override
    public final void i() {
    }
}
