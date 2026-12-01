package defpackage;

import android.content.Context;
public final class pa2 implements k86 {
    public final Context a;
    public final wa2 b;

    public pa2(wa2 wa2Var, Context context) {
        this.b = wa2Var;
        this.a = context;
    }

    @Override
    public final void e() {
        this.b.c0(true);
    }

    @Override
    public final void f() {
        wa2 wa2Var = this.b;
        cw5 cw5Var = new cw5(this.a, wa2Var.m0, wa2Var.Z, wa2Var.p0, wa2Var, wa2Var.a0, true, ae2.T(wa2Var.Y));
        wa2Var.q0 = cw5Var;
        cw5Var.show();
    }

    @Override
    public final void b() {
    }

    @Override
    public final void h() {
    }
}
