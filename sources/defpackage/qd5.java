package defpackage;

import org.telegram.ui.LaunchActivity;
public final class qd5 extends h29 {
    public final sf5 t1;

    public qd5(sf5 sf5Var, LaunchActivity launchActivity, me5 me5Var, bf5 bf5Var, pd5 pd5Var) {
        super(launchActivity, me5Var, bf5Var, pd5Var);
        this.t1 = sf5Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.t1.b.invalidate();
    }
}
