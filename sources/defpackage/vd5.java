package defpackage;

import org.telegram.ui.LaunchActivity;
public final class vd5 extends n29 {
    public final xf5 t1;

    public vd5(xf5 xf5Var, LaunchActivity launchActivity, re5 re5Var, gf5 gf5Var, ud5 ud5Var) {
        super(launchActivity, re5Var, gf5Var, ud5Var);
        this.t1 = xf5Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.t1.b.invalidate();
    }
}
