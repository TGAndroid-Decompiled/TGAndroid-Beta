package defpackage;

import org.telegram.ui.LaunchActivity;
public final class f18 extends e18 {
    public final g18 k0;

    public f18(g18 g18Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = g18Var;
    }

    @Override
    public final void h(float f) {
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity == null) {
            return;
        }
        nr3 nr3Var = launchActivity.y0;
        nr3Var.setScaleX(gl.S1(1.0f, 1.25f, f));
        nr3Var.setScaleY(gl.S1(1.0f, 1.25f, f));
    }

    @Override
    public final void j() {
        g18.a(this.k0);
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity == null) {
            return;
        }
        nr3 nr3Var = launchActivity.y0;
        nr3Var.setScaleX(1.0f);
        nr3Var.setScaleY(1.0f);
    }
}
