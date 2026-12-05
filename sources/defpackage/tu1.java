package defpackage;

import android.content.Context;
public abstract class tu1 extends td9 implements sdb {
    public final bw1 f3;

    public tu1(bw1 bw1Var, Context context, zv1 zv1Var) {
        super(context, zv1Var);
        this.f3 = bw1Var;
    }

    @Override
    public final void b(int[] iArr) {
        bw1 bw1Var = this.f3;
        iArr[0] = ((int) bw1Var.R9) - pl.M(4.0f);
        iArr[1] = io9.f(3.0f, bw1Var.A0.getPaddingBottom(), bw1Var.A0.getMeasuredHeight());
    }
}
