package defpackage;

import org.telegram.ui.LaunchActivity;
public final class vj5 extends pa9 {
    public final yl5 w1;

    public vj5(yl5 yl5Var, LaunchActivity launchActivity, rk5 rk5Var, hl5 hl5Var, uj5 uj5Var) {
        super(launchActivity, rk5Var, hl5Var, uj5Var);
        this.w1 = yl5Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.w1.b.invalidate();
    }
}
