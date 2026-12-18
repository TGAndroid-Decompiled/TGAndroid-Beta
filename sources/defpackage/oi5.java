package defpackage;

import org.telegram.ui.LaunchActivity;
public final class oi5 extends f99 {
    public final rk5 w1;

    public oi5(rk5 rk5Var, LaunchActivity launchActivity, kj5 kj5Var, zj5 zj5Var, ni5 ni5Var) {
        super(launchActivity, kj5Var, zj5Var, ni5Var);
        this.w1 = rk5Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.w1.b.invalidate();
    }
}
