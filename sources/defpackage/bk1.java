package defpackage;

import android.app.Activity;
public final class bk1 extends pc9 {
    public final fk1 d0;

    public bk1(fk1 fk1Var, Activity activity, rtb rtbVar, jk1 jk1Var) {
        super(activity, rtbVar, jk1Var);
        this.d0 = fk1Var;
    }

    @Override
    public final boolean canScrollHorizontally(int i) {
        if (this.d0.x.Q0 && super.canScrollHorizontally(i)) {
            return true;
        }
        return false;
    }
}
