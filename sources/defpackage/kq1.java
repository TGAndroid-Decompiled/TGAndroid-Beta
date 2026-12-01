package defpackage;

import android.app.Activity;
public final class kq1 extends rl1 {
    public final ov1 z2;

    public kq1(ov1 ov1Var, vsb vsbVar, Activity activity) {
        super(vsbVar, activity, false);
        this.z2 = ov1Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float y = getY();
        ov1 ov1Var = this.z2;
        j0(ov1Var.g1.getY() + y, ov1Var.m1.getBackgroundSizeY());
    }
}
