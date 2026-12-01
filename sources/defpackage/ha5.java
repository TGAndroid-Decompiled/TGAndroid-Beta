package defpackage;

import org.telegram.ui.LaunchActivity;
public final class ha5 extends wx8 {
    public final jc5 t1;

    public ha5(jc5 jc5Var, LaunchActivity launchActivity, db5 db5Var, sb5 sb5Var, ga5 ga5Var) {
        super(launchActivity, db5Var, sb5Var, ga5Var);
        this.t1 = jc5Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.t1.b.invalidate();
    }
}
