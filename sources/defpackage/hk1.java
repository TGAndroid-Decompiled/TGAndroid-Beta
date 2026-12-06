package defpackage;

import android.app.Activity;
public final class hk1 extends fe9 {
    public final lk1 d0;

    public hk1(lk1 lk1Var, Activity activity, nvb nvbVar, pk1 pk1Var) {
        super(activity, nvbVar, pk1Var);
        this.d0 = lk1Var;
    }

    @Override
    public final boolean canScrollHorizontally(int i) {
        if (this.d0.x.Q0 && super.canScrollHorizontally(i)) {
            return true;
        }
        return false;
    }
}
