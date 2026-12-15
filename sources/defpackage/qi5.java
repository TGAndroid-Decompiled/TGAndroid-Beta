package defpackage;

import android.content.Context;
public final class qi5 extends qu4 {
    public final zi5 r;

    public qi5(zi5 zi5Var, Context context, int i) {
        super(context, i);
        this.r = zi5Var;
    }

    @Override
    public final void a(gj5 gj5Var) {
        super.a(gj5Var);
        this.r.w0();
    }

    @Override
    public final void b() {
        super.b();
        this.r.w0();
    }

    @Override
    public final void c(gj5 gj5Var) {
        zi5 zi5Var = this.r;
        if (gj5Var == zi5Var.Y) {
            zi5Var.Y = null;
        }
        if (gj5Var == zi5Var.Z) {
            zi5Var.Z = null;
        }
        super.c(gj5Var);
        zi5Var.w0();
    }
}
