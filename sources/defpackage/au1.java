package defpackage;

import android.app.Activity;
public final class au1 extends gk5 {
    public final cw1 X0;

    public au1(cw1 cw1Var, Activity activity) {
        super(activity, 3);
        this.X0 = cw1Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        setTranslationY(((-getTop()) - pl.M(120.0f)) + this.X0.R1);
    }
}
