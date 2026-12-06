package defpackage;

import android.app.Activity;
public final class dr1 extends km1 {
    public final gw1 y2;

    public dr1(gw1 gw1Var, nvb nvbVar, Activity activity) {
        super(nvbVar, activity, false);
        this.y2 = gw1Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float y = getY();
        gw1 gw1Var = this.y2;
        j0(gw1Var.g1.getY() + y, gw1Var.m1.getBackgroundSizeY());
    }
}
