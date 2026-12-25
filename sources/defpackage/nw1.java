package defpackage;

import android.content.Context;
public abstract class nw1 extends un9 implements apb {
    public final wx1 i3;

    public nw1(wx1 wx1Var, Context context, ux1 ux1Var) {
        super(context, ux1Var);
        this.i3 = wx1Var;
    }

    @Override
    public final void b(int[] iArr) {
        wx1 wx1Var = this.i3;
        iArr[0] = ((int) wx1Var.X9) - cn.M(4.0f);
        iArr[1] = hd9.f(3.0f, wx1Var.E0.getPaddingBottom(), wx1Var.E0.getMeasuredHeight());
    }
}
