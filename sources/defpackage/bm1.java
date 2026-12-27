package defpackage;

import android.app.Activity;
public final class bm1 extends ro9 {
    public final fm1 g0;

    public bm1(fm1 fm1Var, Activity activity, krd krdVar, jm1 jm1Var) {
        super(activity, krdVar, jm1Var);
        this.g0 = fm1Var;
    }

    @Override
    public final boolean canScrollHorizontally(int i) {
        if (this.g0.y.T0 && super.canScrollHorizontally(i)) {
            return true;
        }
        return false;
    }
}
