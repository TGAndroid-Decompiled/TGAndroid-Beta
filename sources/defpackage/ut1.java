package defpackage;

import android.content.Context;
public abstract class ut1 extends ra9 implements fab {
    public final cv1 f3;

    public ut1(cv1 cv1Var, Context context, av1 av1Var) {
        super(context, av1Var);
        this.f3 = cv1Var;
    }

    @Override
    public final void b(int[] iArr) {
        cv1 cv1Var = this.f3;
        iArr[0] = ((int) cv1Var.R9) - hl.M(4.0f);
        iArr[1] = jl9.f(3.0f, cv1Var.A0.getPaddingBottom(), cv1Var.A0.getMeasuredHeight());
    }
}
