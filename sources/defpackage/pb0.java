package defpackage;

import android.app.Activity;
public final class pb0 extends xb0 {
    public final ob0 H;

    public pb0(yb0 yb0Var, Activity activity, ob0 ob0Var) {
        super(yb0Var, activity);
        this.H = ob0Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.H.invalidate();
    }
}
