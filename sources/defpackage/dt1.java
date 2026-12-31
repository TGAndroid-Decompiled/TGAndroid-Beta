package defpackage;

import android.app.Activity;
public final class dt1 extends wj5 {
    public final wu1 o1;

    public dt1(wu1 wu1Var, Activity activity) {
        super(activity, 3);
        this.o1 = wu1Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        setTranslationY(((-getTop()) - pm.M(120.0f)) + this.o1.V1);
    }
}
