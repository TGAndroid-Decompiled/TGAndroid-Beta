package defpackage;

import android.content.Context;
public final class mb2 implements nc6 {
    public final Context a;
    public final tb2 b;

    public mb2(tb2 tb2Var, Context context) {
        this.b = tb2Var;
        this.a = context;
    }

    @Override
    public final void d() {
        this.b.d0(true);
    }

    @Override
    public final void f() {
        tb2 tb2Var = this.b;
        a06 a06Var = new a06(this.a, tb2Var.m0, tb2Var.Z, tb2Var.p0, tb2Var, tb2Var.a0, true, bf2.T(tb2Var.Y));
        tb2Var.q0 = a06Var;
        a06Var.show();
    }

    @Override
    public final void a() {
    }

    @Override
    public final void g() {
    }
}
