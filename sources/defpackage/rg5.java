package defpackage;

import android.content.Context;
public final class rg5 extends au4 {
    public final ah5 r;

    public rg5(ah5 ah5Var, Context context, int i) {
        super(context, i);
        this.r = ah5Var;
    }

    @Override
    public final void a(ih5 ih5Var) {
        super.a(ih5Var);
        this.r.v0();
    }

    @Override
    public final void b() {
        super.b();
        this.r.v0();
    }

    @Override
    public final void c(ih5 ih5Var) {
        ah5 ah5Var = this.r;
        if (ih5Var == ah5Var.Y) {
            ah5Var.Y = null;
        }
        if (ih5Var == ah5Var.Z) {
            ah5Var.Z = null;
        }
        super.c(ih5Var);
        ah5Var.v0();
    }
}
