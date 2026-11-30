package defpackage;

import org.telegram.ui.LaunchActivity;
public final class f85 extends kv8 {
    public final ha5 t1;

    public f85(ha5 ha5Var, LaunchActivity launchActivity, b95 b95Var, q95 q95Var, e85 e85Var) {
        super(launchActivity, b95Var, q95Var, e85Var);
        this.t1 = ha5Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.t1.b.invalidate();
    }
}
