package defpackage;

import android.content.Context;
public final class hb2 implements v96 {
    public final Context a;
    public final ob2 b;

    public hb2(ob2 ob2Var, Context context) {
        this.b = ob2Var;
        this.a = context;
    }

    @Override
    public final void e() {
        this.b.d0(true);
    }

    @Override
    public final void g() {
        ob2 ob2Var = this.b;
        lx5 lx5Var = new lx5(this.a, ob2Var.m0, ob2Var.Z, ob2Var.p0, ob2Var, ob2Var.a0, true, se2.T(ob2Var.Y));
        ob2Var.q0 = lx5Var;
        lx5Var.show();
    }

    @Override
    public final void a() {
    }

    @Override
    public final void h() {
    }
}
