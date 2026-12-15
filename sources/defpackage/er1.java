package defpackage;

import android.app.Activity;
public final class er1 extends lm1 {
    public final gw1 y0;

    public er1(gw1 gw1Var, yxb yxbVar, Activity activity) {
        super(yxbVar, activity, false);
        this.y0 = gw1Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float y = getY();
        gw1 gw1Var = this.y0;
        g0(gw1Var.g1.getY() + y, gw1Var.m1.getBackgroundSizeY());
    }
}
