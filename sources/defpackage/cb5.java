package defpackage;

import org.telegram.ui.LaunchActivity;
public final class cb5 extends py8 {
    public final fd5 t1;

    public cb5(fd5 fd5Var, LaunchActivity launchActivity, yb5 yb5Var, nc5 nc5Var, bb5 bb5Var) {
        super(launchActivity, yb5Var, nc5Var, bb5Var);
        this.t1 = fd5Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.t1.b.invalidate();
    }
}
