package defpackage;

import org.telegram.ui.LaunchActivity;
public final class ga5 extends tx8 {
    public final jc5 t1;

    public ga5(jc5 jc5Var, LaunchActivity launchActivity, cb5 cb5Var, rb5 rb5Var, fa5 fa5Var) {
        super(launchActivity, cb5Var, rb5Var, fa5Var);
        this.t1 = jc5Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.t1.b.invalidate();
    }
}
