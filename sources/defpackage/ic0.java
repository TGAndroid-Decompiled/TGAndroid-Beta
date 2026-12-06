package defpackage;

import android.app.Activity;
public final class ic0 extends qc0 {
    public final hc0 H;

    public ic0(rc0 rc0Var, Activity activity, hc0 hc0Var) {
        super(rc0Var, activity);
        this.H = hc0Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.H.invalidate();
    }
}
