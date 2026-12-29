package defpackage;

import android.app.Activity;
public final class rk1 extends eh9 {
    public final vk1 g0;

    public rk1(vk1 vk1Var, Activity activity, ule uleVar, zk1 zk1Var) {
        super(activity, uleVar, zk1Var);
        this.g0 = vk1Var;
    }

    @Override
    public final boolean canScrollHorizontally(int i) {
        if (this.g0.y.T0 && super.canScrollHorizontally(i)) {
            return true;
        }
        return false;
    }
}
