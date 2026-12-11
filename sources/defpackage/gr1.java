package defpackage;

import android.app.Activity;
public final class gr1 extends mm1 {
    public final hw1 y2;

    public gr1(hw1 hw1Var, ewb ewbVar, Activity activity) {
        super(ewbVar, activity, false);
        this.y2 = hw1Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float y = getY();
        hw1 hw1Var = this.y2;
        i0(hw1Var.g1.getY() + y, hw1Var.m1.getBackgroundSizeY());
    }
}
