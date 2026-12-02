package defpackage;

import org.telegram.ui.LaunchActivity;
public final class bb5 extends oy8 {
    public final ed5 t1;

    public bb5(ed5 ed5Var, LaunchActivity launchActivity, xb5 xb5Var, mc5 mc5Var, ab5 ab5Var) {
        super(launchActivity, xb5Var, mc5Var, ab5Var);
        this.t1 = ed5Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.t1.b.invalidate();
    }
}
