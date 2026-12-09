package defpackage;

import android.app.Activity;
public final class nc0 extends vc0 {
    public final mc0 H;

    public nc0(wc0 wc0Var, Activity activity, mc0 mc0Var) {
        super(wc0Var, activity);
        this.H = mc0Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.H.invalidate();
    }
}
