package defpackage;

import android.app.Activity;
public final class cj1 extends p99 {
    public final gj1 d0;

    public cj1(gj1 gj1Var, Activity activity, kqb kqbVar, kj1 kj1Var) {
        super(activity, kqbVar, kj1Var);
        this.d0 = gj1Var;
    }

    @Override
    public final boolean canScrollHorizontally(int i) {
        if (this.d0.x.Q0 && super.canScrollHorizontally(i)) {
            return true;
        }
        return false;
    }
}
