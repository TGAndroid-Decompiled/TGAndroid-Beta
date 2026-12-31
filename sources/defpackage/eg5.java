package defpackage;

import android.content.Context;
public final class eg5 extends zs4 {
    public final mg5 r;

    public eg5(mg5 mg5Var, Context context, int i) {
        super(context, i);
        this.r = mg5Var;
    }

    @Override
    public final void a(sg5 sg5Var) {
        super.a(sg5Var);
        this.r.C0();
    }

    @Override
    public final void b() {
        super.b();
        this.r.C0();
    }

    @Override
    public final void c(sg5 sg5Var) {
        mg5 mg5Var = this.r;
        if (sg5Var == mg5Var.b0) {
            mg5Var.b0 = null;
        }
        if (sg5Var == mg5Var.c0) {
            mg5Var.c0 = null;
        }
        super.c(sg5Var);
        mg5Var.C0();
    }
}
