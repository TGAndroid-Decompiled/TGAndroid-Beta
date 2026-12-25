package defpackage;

import android.content.Context;
public final class ro5 extends qz4 {
    public final ap5 r;

    public ro5(ap5 ap5Var, Context context, int i) {
        super(context, i);
        this.r = ap5Var;
    }

    @Override
    public final void a(hp5 hp5Var) {
        super.a(hp5Var);
        this.r.D0();
    }

    @Override
    public final void b() {
        super.b();
        this.r.D0();
    }

    @Override
    public final void c(hp5 hp5Var) {
        ap5 ap5Var = this.r;
        if (hp5Var == ap5Var.b0) {
            ap5Var.b0 = null;
        }
        if (hp5Var == ap5Var.c0) {
            ap5Var.c0 = null;
        }
        super.c(hp5Var);
        ap5Var.D0();
    }
}
