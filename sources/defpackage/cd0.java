package defpackage;

import android.app.Activity;
public final class cd0 extends kd0 {
    public final bd0 T;

    public cd0(ld0 ld0Var, Activity activity, bd0 bd0Var) {
        super(ld0Var, activity);
        this.T = bd0Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.T.invalidate();
    }
}
