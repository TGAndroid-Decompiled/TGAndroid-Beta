package defpackage;

import android.content.Context;
public final class jf5 extends us4 {
    public final sf5 r;

    public jf5(sf5 sf5Var, Context context, int i) {
        super(context, i);
        this.r = sf5Var;
    }

    @Override
    public final void a(ag5 ag5Var) {
        super.a(ag5Var);
        this.r.u0();
    }

    @Override
    public final void b() {
        super.b();
        this.r.u0();
    }

    @Override
    public final void c(ag5 ag5Var) {
        sf5 sf5Var = this.r;
        if (ag5Var == sf5Var.Y) {
            sf5Var.Y = null;
        }
        if (ag5Var == sf5Var.Z) {
            sf5Var.Z = null;
        }
        super.c(ag5Var);
        sf5Var.u0();
    }
}
