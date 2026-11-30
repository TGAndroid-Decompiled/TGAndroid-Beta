package defpackage;

import android.app.Activity;
public final class at1 extends jh5 {
    public final cv1 X0;

    public at1(cv1 cv1Var, Activity activity) {
        super(activity, 3);
        this.X0 = cv1Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        setTranslationY(((-getTop()) - gl.M(120.0f)) + this.X0.R1);
    }
}
