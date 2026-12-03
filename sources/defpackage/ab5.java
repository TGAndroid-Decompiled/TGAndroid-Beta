package defpackage;

import org.telegram.ui.LaunchActivity;
public final class ab5 extends ny8 {
    public final dd5 t1;

    public ab5(dd5 dd5Var, LaunchActivity launchActivity, wb5 wb5Var, lc5 lc5Var, za5 za5Var) {
        super(launchActivity, wb5Var, lc5Var, za5Var);
        this.t1 = dd5Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.t1.b.invalidate();
    }
}
