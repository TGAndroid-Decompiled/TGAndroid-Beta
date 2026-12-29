package defpackage;

import android.content.Context;
public abstract class uu1 extends ch9 implements dgb {
    public final yv1 i3;

    public uu1(yv1 yv1Var, Context context, wv1 wv1Var) {
        super(context, wv1Var);
        this.i3 = yv1Var;
    }

    @Override
    public final void b(int[] iArr) {
        yv1 yv1Var = this.i3;
        iArr[0] = ((int) yv1Var.Y9) - nm.M(4.0f);
        iArr[1] = y69.f(3.0f, yv1Var.E0.getPaddingBottom(), yv1Var.E0.getMeasuredHeight());
    }
}
