package defpackage;

import android.content.Context;
public final class ce5 extends xr4 {
    public final le5 r;

    public ce5(le5 le5Var, Context context, int i) {
        super(context, i);
        this.r = le5Var;
    }

    @Override
    public final void a(te5 te5Var) {
        super.a(te5Var);
        this.r.v0();
    }

    @Override
    public final void b() {
        super.b();
        this.r.v0();
    }

    @Override
    public final void c(te5 te5Var) {
        le5 le5Var = this.r;
        if (te5Var == le5Var.Y) {
            le5Var.Y = null;
        }
        if (te5Var == le5Var.Z) {
            le5Var.Z = null;
        }
        super.c(te5Var);
        le5Var.v0();
    }
}
