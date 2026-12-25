package defpackage;

import android.app.Activity;
public final class tv1 extends ss5 {
    public final wx1 o1;

    public tv1(wx1 wx1Var, Activity activity) {
        super(activity, 3);
        this.o1 = wx1Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        setTranslationY(((-getTop()) - cn.M(120.0f)) + this.o1.V1);
    }
}
