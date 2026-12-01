package defpackage;

import android.app.Activity;
public final class mt1 extends lj5 {
    public final ov1 X0;

    public mt1(ov1 ov1Var, Activity activity) {
        super(activity, 3);
        this.X0 = ov1Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        setTranslationY(((-getTop()) - gl.M(120.0f)) + this.X0.R1);
    }
}
