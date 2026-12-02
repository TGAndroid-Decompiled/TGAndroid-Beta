package defpackage;

import android.content.Context;
public final class dg5 extends nt4 {
    public final mg5 r;

    public dg5(mg5 mg5Var, Context context, int i) {
        super(context, i);
        this.r = mg5Var;
    }

    @Override
    public final void a(ug5 ug5Var) {
        super.a(ug5Var);
        this.r.v0();
    }

    @Override
    public final void b() {
        super.b();
        this.r.v0();
    }

    @Override
    public final void c(ug5 ug5Var) {
        mg5 mg5Var = this.r;
        if (ug5Var == mg5Var.Y) {
            mg5Var.Y = null;
        }
        if (ug5Var == mg5Var.Z) {
            mg5Var.Z = null;
        }
        super.c(ug5Var);
        mg5Var.v0();
    }
}
