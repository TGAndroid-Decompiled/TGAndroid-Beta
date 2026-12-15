package defpackage;

import android.app.Activity;
public final class lu7 extends eec {
    public final mu7 x;

    public lu7(mu7 mu7Var, Activity activity, ayb aybVar) {
        super(activity, aybVar);
        this.x = mu7Var;
    }

    @Override
    public final void updateColors() {
        super.updateColors();
        this.c.setTextColor(eyb.u0(eyb.F6, this.x.getResourceProvider()));
    }
}
