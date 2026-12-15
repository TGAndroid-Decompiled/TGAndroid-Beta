package defpackage;

import org.telegram.ui.LaunchActivity;
public final class td5 extends l29 {
    public final vf5 t1;

    public td5(vf5 vf5Var, LaunchActivity launchActivity, pe5 pe5Var, ef5 ef5Var, sd5 sd5Var) {
        super(launchActivity, pe5Var, ef5Var, sd5Var);
        this.t1 = vf5Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.t1.b.invalidate();
    }
}
