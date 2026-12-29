package defpackage;

import android.app.Activity;
public final class bu1 extends an5 {
    public final yv1 o1;

    public bu1(yv1 yv1Var, Activity activity) {
        super(activity, 3);
        this.o1 = yv1Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        setTranslationY(((-getTop()) - nm.M(120.0f)) + this.o1.V1);
    }
}
