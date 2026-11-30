package defpackage;

import android.content.Context;
public final class ke5 extends xr4 {
    public final te5 r;

    public ke5(te5 te5Var, Context context, int i) {
        super(context, i);
        this.r = te5Var;
    }

    @Override
    public final void a(bf5 bf5Var) {
        super.a(bf5Var);
        this.r.u0();
    }

    @Override
    public final void b() {
        super.b();
        this.r.u0();
    }

    @Override
    public final void c(bf5 bf5Var) {
        te5 te5Var = this.r;
        if (bf5Var == te5Var.Y) {
            te5Var.Y = null;
        }
        if (bf5Var == te5Var.Z) {
            te5Var.Z = null;
        }
        super.c(bf5Var);
        te5Var.u0();
    }
}
