package defpackage;

import android.app.Activity;
public final class ir1 extends pm1 {
    public final kw1 y2;

    public ir1(kw1 kw1Var, iwb iwbVar, Activity activity) {
        super(iwbVar, activity, false);
        this.y2 = kw1Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float y = getY();
        kw1 kw1Var = this.y2;
        i0(kw1Var.g1.getY() + y, kw1Var.m1.getBackgroundSizeY());
    }
}
