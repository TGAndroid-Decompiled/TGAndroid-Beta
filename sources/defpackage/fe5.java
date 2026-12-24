package defpackage;

import org.telegram.ui.LaunchActivity;
public final class fe5 extends y39 {
    public final jg5 t1;

    public fe5(jg5 jg5Var, LaunchActivity launchActivity, bf5 bf5Var, rf5 rf5Var, ee5 ee5Var) {
        super(launchActivity, bf5Var, rf5Var, ee5Var);
        this.t1 = jg5Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.t1.b.invalidate();
    }
}
