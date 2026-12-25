package defpackage;

import org.telegram.ui.LaunchActivity;
public final class rj5 extends q99 {
    public final ul5 w1;

    public rj5(ul5 ul5Var, LaunchActivity launchActivity, nk5 nk5Var, dl5 dl5Var, qj5 qj5Var) {
        super(launchActivity, nk5Var, dl5Var, qj5Var);
        this.w1 = ul5Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.w1.b.invalidate();
    }
}
