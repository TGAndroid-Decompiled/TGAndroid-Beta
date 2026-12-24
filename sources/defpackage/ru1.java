package defpackage;

import android.content.Context;
public abstract class ru1 extends bi9 implements eib {
    public final zv1 f3;

    public ru1(zv1 zv1Var, Context context, xv1 xv1Var) {
        super(context, xv1Var);
        this.f3 = zv1Var;
    }

    @Override
    public final void b(int[] iArr) {
        zv1 zv1Var = this.f3;
        iArr[0] = ((int) zv1Var.T9) - bm.M(4.0f);
        iArr[1] = nu9.f(3.0f, zv1Var.B0.getPaddingBottom(), zv1Var.B0.getMeasuredHeight());
    }
}
