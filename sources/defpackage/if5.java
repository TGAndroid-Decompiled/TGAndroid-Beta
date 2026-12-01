package defpackage;

import android.content.Context;
public final class if5 extends ts4 {
    public final rf5 r;

    public if5(rf5 rf5Var, Context context, int i) {
        super(context, i);
        this.r = rf5Var;
    }

    @Override
    public final void a(zf5 zf5Var) {
        super.a(zf5Var);
        this.r.v0();
    }

    @Override
    public final void b() {
        super.b();
        this.r.v0();
    }

    @Override
    public final void c(zf5 zf5Var) {
        rf5 rf5Var = this.r;
        if (zf5Var == rf5Var.Y) {
            rf5Var.Y = null;
        }
        if (zf5Var == rf5Var.Z) {
            rf5Var.Z = null;
        }
        super.c(zf5Var);
        rf5Var.v0();
    }
}
