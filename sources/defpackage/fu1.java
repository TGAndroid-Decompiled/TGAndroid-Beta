package defpackage;

import android.app.Activity;
public final class fu1 extends sm5 {
    public final gw1 l1;

    public fu1(gw1 gw1Var, Activity activity) {
        super(activity, 3);
        this.l1 = gw1Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        setTranslationY(((-getTop()) - bm.M(120.0f)) + this.l1.R1);
    }
}
