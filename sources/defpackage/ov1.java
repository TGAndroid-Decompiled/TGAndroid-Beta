package defpackage;

import android.app.Activity;
public final class ov1 extends ns5 {
    public final rx1 o1;

    public ov1(rx1 rx1Var, Activity activity) {
        super(activity, 3);
        this.o1 = rx1Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        setTranslationY(((-getTop()) - an.M(120.0f)) + this.o1.V1);
    }
}
