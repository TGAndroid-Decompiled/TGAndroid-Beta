package defpackage;

import android.content.Context;
public abstract class rv1 extends bn9 implements bob {
    public final zw1 j3;

    public rv1(zw1 zw1Var, Context context, xw1 xw1Var) {
        super(context, xw1Var);
        this.j3 = zw1Var;
    }

    @Override
    public final void b(int[] iArr) {
        zw1 zw1Var = this.j3;
        iArr[0] = ((int) zw1Var.V9) - cm.M(4.0f);
        iArr[1] = le9.g(3.0f, zw1Var.D0.getPaddingBottom(), zw1Var.D0.getMeasuredHeight());
    }
}
