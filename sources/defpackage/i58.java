package defpackage;

import org.telegram.ui.LaunchActivity;
public final class i58 extends g58 {
    public final j58 n0;

    public i58(j58 j58Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.n0 = j58Var;
    }

    @Override
    public final void h(float f) {
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity == null) {
            return;
        }
        ft3 ft3Var = launchActivity.B0;
        ft3Var.setScaleX(pm.V1(1.0f, 1.25f, f));
        ft3Var.setScaleY(pm.V1(1.0f, 1.25f, f));
    }

    @Override
    public final void j() {
        j58.a(this.n0);
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity == null) {
            return;
        }
        ft3 ft3Var = launchActivity.B0;
        ft3Var.setScaleX(1.0f);
        ft3Var.setScaleY(1.0f);
    }
}
