package defpackage;

import android.content.Context;
public final class eg5 extends ot4 {
    public final ng5 r;

    public eg5(ng5 ng5Var, Context context, int i) {
        super(context, i);
        this.r = ng5Var;
    }

    @Override
    public final void a(vg5 vg5Var) {
        super.a(vg5Var);
        this.r.v0();
    }

    @Override
    public final void b() {
        super.b();
        this.r.v0();
    }

    @Override
    public final void c(vg5 vg5Var) {
        ng5 ng5Var = this.r;
        if (vg5Var == ng5Var.Y) {
            ng5Var.Y = null;
        }
        if (vg5Var == ng5Var.Z) {
            ng5Var.Z = null;
        }
        super.c(vg5Var);
        ng5Var.v0();
    }
}
