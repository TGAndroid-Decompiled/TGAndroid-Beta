package defpackage;

import android.content.Context;
public final class ti5 extends tu4 {
    public final cj5 r;

    public ti5(cj5 cj5Var, Context context, int i) {
        super(context, i);
        this.r = cj5Var;
    }

    @Override
    public final void a(jj5 jj5Var) {
        super.a(jj5Var);
        this.r.w0();
    }

    @Override
    public final void b() {
        super.b();
        this.r.w0();
    }

    @Override
    public final void c(jj5 jj5Var) {
        cj5 cj5Var = this.r;
        if (jj5Var == cj5Var.Y) {
            cj5Var.Y = null;
        }
        if (jj5Var == cj5Var.Z) {
            cj5Var.Z = null;
        }
        super.c(jj5Var);
        cj5Var.w0();
    }
}
