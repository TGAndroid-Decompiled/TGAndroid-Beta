package defpackage;

import android.content.Context;
public final class rd2 implements oi6 {
    public final Context a;
    public final yd2 b;

    public rd2(yd2 yd2Var, Context context) {
        this.b = yd2Var;
        this.a = context;
    }

    @Override
    public final void d() {
        this.b.k0(true);
    }

    @Override
    public final void e() {
        yd2 yd2Var = this.b;
        a66 a66Var = new a66(this.a, yd2Var.p0, yd2Var.c0, yd2Var.s0, yd2Var, yd2Var.d0, true, hh2.T(yd2Var.b0));
        yd2Var.t0 = a66Var;
        a66Var.show();
    }

    @Override
    public final void a() {
    }

    @Override
    public final void f() {
    }
}
