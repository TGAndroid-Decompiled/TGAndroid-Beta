package defpackage;

import android.app.Activity;
public final class iu1 extends yl5 {
    public final kw1 l1;

    public iu1(kw1 kw1Var, Activity activity) {
        super(activity, 3);
        this.l1 = kw1Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        setTranslationY(((-getTop()) - bm.M(120.0f)) + this.l1.R1);
    }
}
