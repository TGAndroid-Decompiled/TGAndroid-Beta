package defpackage;

import android.app.Activity;
public final class fc0 extends nc0 {
    public final ec0 H;

    public fc0(oc0 oc0Var, Activity activity, ec0 ec0Var) {
        super(oc0Var, activity);
        this.H = ec0Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.H.invalidate();
    }
}
