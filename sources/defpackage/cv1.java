package defpackage;

import android.content.Context;
public abstract class cv1 extends hf9 implements xeb {
    public final kw1 g3;

    public cv1(kw1 kw1Var, Context context, iw1 iw1Var) {
        super(context, iw1Var);
        this.g3 = kw1Var;
    }

    @Override
    public final void b(int[] iArr) {
        kw1 kw1Var = this.g3;
        iArr[0] = ((int) kw1Var.R9) - bm.M(4.0f);
        iArr[1] = op9.f(3.0f, kw1Var.A0.getPaddingBottom(), kw1Var.A0.getMeasuredHeight());
    }
}
