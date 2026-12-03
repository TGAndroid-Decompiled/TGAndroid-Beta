package defpackage;

import android.content.Context;
public final class cg5 extends mt4 {
    public final lg5 r;

    public cg5(lg5 lg5Var, Context context, int i) {
        super(context, i);
        this.r = lg5Var;
    }

    @Override
    public final void a(tg5 tg5Var) {
        super.a(tg5Var);
        this.r.v0();
    }

    @Override
    public final void b() {
        super.b();
        this.r.v0();
    }

    @Override
    public final void c(tg5 tg5Var) {
        lg5 lg5Var = this.r;
        if (tg5Var == lg5Var.Y) {
            lg5Var.Y = null;
        }
        if (tg5Var == lg5Var.Z) {
            lg5Var.Z = null;
        }
        super.c(tg5Var);
        lg5Var.v0();
    }
}
