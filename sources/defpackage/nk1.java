package defpackage;

import android.app.Activity;
public final class nk1 extends hg9 {
    public final rk1 d0;

    public nk1(rk1 rk1Var, Activity activity, ayb aybVar, vk1 vk1Var) {
        super(activity, aybVar, vk1Var);
        this.d0 = rk1Var;
    }

    @Override
    public final boolean canScrollHorizontally(int i) {
        if (this.d0.y.Q0 && super.canScrollHorizontally(i)) {
            return true;
        }
        return false;
    }
}
