package defpackage;

import android.app.Activity;
public final class kk1 extends ei9 {
    public final ok1 d0;

    public kk1(ok1 ok1Var, Activity activity, k0c k0cVar, sk1 sk1Var) {
        super(activity, k0cVar, sk1Var);
        this.d0 = ok1Var;
    }

    @Override
    public final boolean canScrollHorizontally(int i) {
        if (this.d0.y.Q0 && super.canScrollHorizontally(i)) {
            return true;
        }
        return false;
    }
}
