package defpackage;

import org.telegram.ui.LaunchActivity;
public final class m38 extends l38 {
    public final n38 k0;

    public m38(n38 n38Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = n38Var;
    }

    @Override
    public final void h(float f) {
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity == null) {
            return;
        }
        ks3 ks3Var = launchActivity.y0;
        ks3Var.setScaleX(gl.S1(1.0f, 1.25f, f));
        ks3Var.setScaleY(gl.S1(1.0f, 1.25f, f));
    }

    @Override
    public final void j() {
        n38.a(this.k0);
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity == null) {
            return;
        }
        ks3 ks3Var = launchActivity.y0;
        ks3Var.setScaleX(1.0f);
        ks3Var.setScaleY(1.0f);
    }
}
