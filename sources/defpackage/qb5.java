package defpackage;

import org.telegram.ui.LaunchActivity;
public final class qb5 extends g09 {
    public final td5 t1;

    public qb5(td5 td5Var, LaunchActivity launchActivity, mc5 mc5Var, bd5 bd5Var, pb5 pb5Var) {
        super(launchActivity, mc5Var, bd5Var, pb5Var);
        this.t1 = td5Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.t1.b.invalidate();
    }
}
