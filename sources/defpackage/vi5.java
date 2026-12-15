package defpackage;

import android.content.Context;
public final class vi5 extends tu4 {
    public final ej5 r;

    public vi5(ej5 ej5Var, Context context, int i) {
        super(context, i);
        this.r = ej5Var;
    }

    @Override
    public final void a(lj5 lj5Var) {
        super.a(lj5Var);
        this.r.w0();
    }

    @Override
    public final void b() {
        super.b();
        this.r.w0();
    }

    @Override
    public final void c(lj5 lj5Var) {
        ej5 ej5Var = this.r;
        if (lj5Var == ej5Var.Y) {
            ej5Var.Y = null;
        }
        if (lj5Var == ej5Var.Z) {
            ej5Var.Z = null;
        }
        super.c(lj5Var);
        ej5Var.w0();
    }
}
