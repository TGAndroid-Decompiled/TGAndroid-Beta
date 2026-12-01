package defpackage;

import android.app.Activity;
public final class oj1 extends vb9 {
    public final sj1 d0;

    public oj1(sj1 sj1Var, Activity activity, vsb vsbVar, wj1 wj1Var) {
        super(activity, vsbVar, wj1Var);
        this.d0 = sj1Var;
    }

    @Override
    public final boolean canScrollHorizontally(int i) {
        if (this.d0.x.Q0 && super.canScrollHorizontally(i)) {
            return true;
        }
        return false;
    }
}
