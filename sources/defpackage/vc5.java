package defpackage;

import org.telegram.ui.LaunchActivity;
public final class vc5 extends e19 {
    public final xe5 t1;

    public vc5(xe5 xe5Var, LaunchActivity launchActivity, rd5 rd5Var, ge5 ge5Var, uc5 uc5Var) {
        super(launchActivity, rd5Var, ge5Var, uc5Var);
        this.t1 = xe5Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.t1.b.invalidate();
    }
}
