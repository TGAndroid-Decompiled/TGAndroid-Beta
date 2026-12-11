package defpackage;

import android.app.Activity;
public final class fu1 extends xl5 {
    public final hw1 l1;

    public fu1(hw1 hw1Var, Activity activity) {
        super(activity, 3);
        this.l1 = hw1Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        setTranslationY(((-getTop()) - am.M(120.0f)) + this.l1.R1);
    }
}
