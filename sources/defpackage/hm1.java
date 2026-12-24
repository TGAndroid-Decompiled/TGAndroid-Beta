package defpackage;

import android.app.Activity;
public final class hm1 extends xo9 {
    public final lm1 g0;

    public hm1(lm1 lm1Var, Activity activity, h8c h8cVar, pm1 pm1Var) {
        super(activity, h8cVar, pm1Var);
        this.g0 = lm1Var;
    }

    @Override
    public final boolean canScrollHorizontally(int i) {
        if (this.g0.y.T0 && super.canScrollHorizontally(i)) {
            return true;
        }
        return false;
    }
}
