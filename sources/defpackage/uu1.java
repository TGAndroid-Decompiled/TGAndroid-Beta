package defpackage;

import android.content.Context;
public abstract class uu1 extends mc9 implements dcb {
    public final cw1 f3;

    public uu1(cw1 cw1Var, Context context, aw1 aw1Var) {
        super(context, aw1Var);
        this.f3 = cw1Var;
    }

    @Override
    public final void b(int[] iArr) {
        cw1 cw1Var = this.f3;
        iArr[0] = ((int) cw1Var.R9) - pl.M(4.0f);
        iArr[1] = ep9.f(3.0f, cw1Var.A0.getPaddingBottom(), cw1Var.A0.getMeasuredHeight());
    }
}
