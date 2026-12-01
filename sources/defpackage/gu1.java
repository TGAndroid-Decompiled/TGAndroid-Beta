package defpackage;

import android.content.Context;
public abstract class gu1 extends ub9 implements kbb {
    public final ov1 f3;

    public gu1(ov1 ov1Var, Context context, mv1 mv1Var) {
        super(context, mv1Var);
        this.f3 = ov1Var;
    }

    @Override
    public final void b(int[] iArr) {
        ov1 ov1Var = this.f3;
        iArr[0] = ((int) ov1Var.R9) - gl.M(4.0f);
        iArr[1] = nm9.f(3.0f, ov1Var.A0.getPaddingBottom(), ov1Var.A0.getMeasuredHeight());
    }
}
