package defpackage;

import org.telegram.ui.LaunchActivity;
public final class bf8 extends af8 {
    public final cf8 n0;

    public bf8(cf8 cf8Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.n0 = cf8Var;
    }

    @Override
    public final void h(float f) {
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity == null) {
            return;
        }
        zx3 zx3Var = launchActivity.B0;
        zx3Var.setScaleX(cn.V1(1.0f, 1.25f, f));
        zx3Var.setScaleY(cn.V1(1.0f, 1.25f, f));
    }

    @Override
    public final void j() {
        cf8.a(this.n0);
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity == null) {
            return;
        }
        zx3 zx3Var = launchActivity.B0;
        zx3Var.setScaleX(1.0f);
        zx3Var.setScaleY(1.0f);
    }
}
