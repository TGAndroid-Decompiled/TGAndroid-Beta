package defpackage;

import org.telegram.ui.LaunchActivity;
public final class j95 extends tw8 {
    public final lb5 t1;

    public j95(lb5 lb5Var, LaunchActivity launchActivity, fa5 fa5Var, ua5 ua5Var, i95 i95Var) {
        super(launchActivity, fa5Var, ua5Var, i95Var);
        this.t1 = lb5Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.t1.b.invalidate();
    }
}
