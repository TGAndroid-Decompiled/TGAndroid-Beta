package defpackage;

import android.app.Activity;
public final class ck1 extends qc9 {
    public final gk1 d0;

    public ck1(gk1 gk1Var, Activity activity, stb stbVar, kk1 kk1Var) {
        super(activity, stbVar, kk1Var);
        this.d0 = gk1Var;
    }

    @Override
    public final boolean canScrollHorizontally(int i) {
        if (this.d0.x.Q0 && super.canScrollHorizontally(i)) {
            return true;
        }
        return false;
    }
}
