package defpackage;

import android.app.Activity;
public final class fm1 extends xn9 {
    public final jm1 g0;

    public fm1(jm1 jm1Var, Activity activity, z6c z6cVar, nm1 nm1Var) {
        super(activity, z6cVar, nm1Var);
        this.g0 = jm1Var;
    }

    @Override
    public final boolean canScrollHorizontally(int i) {
        if (this.g0.y.T0 && super.canScrollHorizontally(i)) {
            return true;
        }
        return false;
    }
}
