package defpackage;

import android.content.Context;
public abstract class tu1 extends kf9 implements jeb {
    public final yv1 i3;

    public tu1(yv1 yv1Var, Context context, wv1 wv1Var) {
        super(context, wv1Var);
        this.i3 = yv1Var;
    }

    @Override
    public final void b(int[] iArr) {
        yv1 yv1Var = this.i3;
        iArr[0] = ((int) yv1Var.Y9) - nm.M(4.0f);
        iArr[1] = g59.f(3.0f, yv1Var.E0.getPaddingBottom(), yv1Var.E0.getMeasuredHeight());
    }
}
