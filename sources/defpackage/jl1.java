package defpackage;

import android.app.Activity;
public final class jl1 extends en9 {
    public final nl1 g0;

    public jl1(nl1 nl1Var, Activity activity, f6c f6cVar, rl1 rl1Var) {
        super(activity, f6cVar, rl1Var);
        this.g0 = nl1Var;
    }

    @Override
    public final boolean canScrollHorizontally(int i) {
        if (this.g0.y.T0 && super.canScrollHorizontally(i)) {
            return true;
        }
        return false;
    }
}
