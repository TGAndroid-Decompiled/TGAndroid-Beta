package defpackage;

import org.telegram.ui.LaunchActivity;
public final class t98 extends r98 {
    public final u98 n0;

    public t98(u98 u98Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.n0 = u98Var;
    }

    @Override
    public final void h(float f) {
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity == null) {
            return;
        }
        vu3 vu3Var = launchActivity.B0;
        vu3Var.setScaleX(nm.V1(1.0f, 1.25f, f));
        vu3Var.setScaleY(nm.V1(1.0f, 1.25f, f));
    }

    @Override
    public final void j() {
        u98.a(this.n0);
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity == null) {
            return;
        }
        vu3 vu3Var = launchActivity.B0;
        vu3Var.setScaleX(1.0f);
        vu3Var.setScaleY(1.0f);
    }
}
