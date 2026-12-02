package defpackage;

import android.app.Activity;
public final class cc0 extends kc0 {
    public final bc0 H;

    public cc0(lc0 lc0Var, Activity activity, bc0 bc0Var) {
        super(lc0Var, activity);
        this.H = bc0Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.H.invalidate();
    }
}
