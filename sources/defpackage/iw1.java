package defpackage;

import android.content.Context;
public abstract class iw1 extends oo9 implements tpb {
    public final rx1 i3;

    public iw1(rx1 rx1Var, Context context, px1 px1Var) {
        super(context, px1Var);
        this.i3 = rx1Var;
    }

    @Override
    public final void b(int[] iArr) {
        rx1 rx1Var = this.i3;
        iArr[0] = ((int) rx1Var.Y9) - an.M(4.0f);
        iArr[1] = de9.f(3.0f, rx1Var.E0.getPaddingBottom(), rx1Var.E0.getMeasuredHeight());
    }
}
