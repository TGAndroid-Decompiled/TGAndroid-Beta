package defpackage;

import android.app.Activity;
public final class qk1 extends mf9 {
    public final uk1 g0;

    public qk1(uk1 uk1Var, Activity activity, wie wieVar, yk1 yk1Var) {
        super(activity, wieVar, yk1Var);
        this.g0 = uk1Var;
    }

    @Override
    public final boolean canScrollHorizontally(int i) {
        if (this.g0.y.T0 && super.canScrollHorizontally(i)) {
            return true;
        }
        return false;
    }
}
