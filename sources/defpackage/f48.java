package defpackage;

import org.telegram.ui.LaunchActivity;
public final class f48 extends e48 {
    public final g48 k0;

    public f48(g48 g48Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = g48Var;
    }

    @Override
    public final void h(float f) {
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity == null) {
            return;
        }
        ft3 ft3Var = launchActivity.y0;
        ft3Var.setScaleX(pl.T1(1.0f, 1.25f, f));
        ft3Var.setScaleY(pl.T1(1.0f, 1.25f, f));
    }

    @Override
    public final void j() {
        g48.a(this.k0);
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity == null) {
            return;
        }
        ft3 ft3Var = launchActivity.y0;
        ft3Var.setScaleX(1.0f);
        ft3Var.setScaleY(1.0f);
    }
}
