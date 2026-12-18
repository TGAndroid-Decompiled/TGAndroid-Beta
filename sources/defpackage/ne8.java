package defpackage;

import org.telegram.ui.LaunchActivity;
public final class ne8 extends me8 {
    public final oe8 n0;

    public ne8(oe8 oe8Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.n0 = oe8Var;
    }

    @Override
    public final void h(float f) {
        LaunchActivity launchActivity = LaunchActivity.L1;
        if (launchActivity == null) {
            return;
        }
        tw3 tw3Var = launchActivity.B0;
        tw3Var.setScaleX(cm.U1(1.0f, 1.25f, f));
        tw3Var.setScaleY(cm.U1(1.0f, 1.25f, f));
    }

    @Override
    public final void j() {
        oe8.a(this.n0);
        LaunchActivity launchActivity = LaunchActivity.L1;
        if (launchActivity == null) {
            return;
        }
        tw3 tw3Var = launchActivity.B0;
        tw3Var.setScaleX(1.0f);
        tw3Var.setScaleY(1.0f);
    }
}
