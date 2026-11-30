package defpackage;

import android.app.Activity;
public final class cj1 extends va9 {
    public final gj1 d0;

    public cj1(gj1 gj1Var, Activity activity, trb trbVar, kj1 kj1Var) {
        super(activity, trbVar, kj1Var);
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
