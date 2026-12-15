package defpackage;

import android.content.Context;
public final class si5 extends su4 {
    public final bj5 r;

    public si5(bj5 bj5Var, Context context, int i) {
        super(context, i);
        this.r = bj5Var;
    }

    @Override
    public final void a(ij5 ij5Var) {
        super.a(ij5Var);
        this.r.w0();
    }

    @Override
    public final void b() {
        super.b();
        this.r.w0();
    }

    @Override
    public final void c(ij5 ij5Var) {
        bj5 bj5Var = this.r;
        if (ij5Var == bj5Var.Y) {
            bj5Var.Y = null;
        }
        if (ij5Var == bj5Var.Z) {
            bj5Var.Z = null;
        }
        super.c(ij5Var);
        bj5Var.w0();
    }
}
