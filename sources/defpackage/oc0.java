package defpackage;

import android.app.Activity;
public final class oc0 extends wc0 {
    public final nc0 Q;

    public oc0(xc0 xc0Var, Activity activity, nc0 nc0Var) {
        super(xc0Var, activity);
        this.Q = nc0Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.Q.invalidate();
    }
}
