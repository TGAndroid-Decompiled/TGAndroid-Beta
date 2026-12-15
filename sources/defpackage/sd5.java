package defpackage;

import org.telegram.ui.LaunchActivity;
public final class sd5 extends k29 {
    public final uf5 t1;

    public sd5(uf5 uf5Var, LaunchActivity launchActivity, oe5 oe5Var, df5 df5Var, rd5 rd5Var) {
        super(launchActivity, oe5Var, df5Var, rd5Var);
        this.t1 = uf5Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.t1.b.invalidate();
    }
}
