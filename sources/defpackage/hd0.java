package defpackage;

import android.app.Activity;
public final class hd0 extends pd0 {
    public final gd0 T;

    public hd0(qd0 qd0Var, Activity activity, gd0 gd0Var) {
        super(qd0Var, activity);
        this.T = gd0Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.T.invalidate();
    }
}
