package defpackage;

import android.content.Context;
public abstract class ru1 extends u99 implements g9b {
    public final zv1 f3;

    public ru1(zv1 zv1Var, Context context, xv1 xv1Var) {
        super(context, xv1Var);
        this.f3 = zv1Var;
    }

    @Override
    public final void b(int[] iArr) {
        zv1 zv1Var = this.f3;
        iArr[0] = ((int) zv1Var.Q9) - hm.L(4.0f);
        iArr[1] = mk9.f(3.0f, zv1Var.A0.getPaddingBottom(), zv1Var.A0.getMeasuredHeight());
    }
}
