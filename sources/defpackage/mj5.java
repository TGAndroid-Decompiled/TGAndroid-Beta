package defpackage;

import org.telegram.ui.LaunchActivity;
public final class mj5 extends la9 {
    public final pl5 w1;

    public mj5(pl5 pl5Var, LaunchActivity launchActivity, ik5 ik5Var, yk5 yk5Var, lj5 lj5Var) {
        super(launchActivity, ik5Var, yk5Var, lj5Var);
        this.w1 = pl5Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.w1.b.invalidate();
    }
}
