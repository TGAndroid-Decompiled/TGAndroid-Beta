package defpackage;

import android.content.Context;
public abstract class pw1 extends uo9 implements aqb {
    public final yx1 i3;

    public pw1(yx1 yx1Var, Context context, wx1 wx1Var) {
        super(context, wx1Var);
        this.i3 = yx1Var;
    }

    @Override
    public final void b(int[] iArr) {
        yx1 yx1Var = this.i3;
        iArr[0] = ((int) yx1Var.X9) - cn.M(4.0f);
        iArr[1] = dg9.f(3.0f, yx1Var.E0.getPaddingBottom(), yx1Var.E0.getMeasuredHeight());
    }
}
