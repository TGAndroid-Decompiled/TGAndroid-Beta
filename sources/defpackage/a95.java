package defpackage;

import org.telegram.ui.LaunchActivity;
public final class a95 extends tv8 {
    public final db5 t1;

    public a95(db5 db5Var, LaunchActivity launchActivity, w95 w95Var, la5 la5Var, z85 z85Var) {
        super(launchActivity, w95Var, la5Var, z85Var);
        this.t1 = db5Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.t1.b.invalidate();
    }
}
