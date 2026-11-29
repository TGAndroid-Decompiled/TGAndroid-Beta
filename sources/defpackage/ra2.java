package defpackage;

import android.content.Context;
public final class ra2 implements f76 {
    public final Context a;
    public final ya2 b;

    public ra2(ya2 ya2Var, Context context) {
        this.b = ya2Var;
        this.a = context;
    }

    @Override
    public final void e() {
        this.b.d0(true);
    }

    @Override
    public final void f() {
        ya2 ya2Var = this.b;
        wu5 wu5Var = new wu5(this.a, ya2Var.m0, ya2Var.Z, ya2Var.p0, ya2Var, ya2Var.a0, true, de2.T(ya2Var.Y));
        ya2Var.q0 = wu5Var;
        wu5Var.show();
    }

    @Override
    public final void b() {
    }

    @Override
    public final void g() {
    }
}
