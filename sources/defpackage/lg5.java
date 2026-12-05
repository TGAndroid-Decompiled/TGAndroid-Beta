package defpackage;

import android.content.Context;
public final class lg5 extends wt4 {
    public final ug5 r;

    public lg5(ug5 ug5Var, Context context, int i) {
        super(context, i);
        this.r = ug5Var;
    }

    @Override
    public final void a(ch5 ch5Var) {
        super.a(ch5Var);
        this.r.v0();
    }

    @Override
    public final void b() {
        super.b();
        this.r.v0();
    }

    @Override
    public final void c(ch5 ch5Var) {
        ug5 ug5Var = this.r;
        if (ch5Var == ug5Var.Y) {
            ug5Var.Y = null;
        }
        if (ch5Var == ug5Var.Z) {
            ug5Var.Z = null;
        }
        super.c(ch5Var);
        ug5Var.v0();
    }
}
