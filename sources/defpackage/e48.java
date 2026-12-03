package defpackage;

import org.telegram.ui.LaunchActivity;
public final class e48 extends d48 {
    public final f48 k0;

    public e48(f48 f48Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = f48Var;
    }

    @Override
    public final void h(float f) {
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity == null) {
            return;
        }
        et3 et3Var = launchActivity.y0;
        et3Var.setScaleX(ol.S1(1.0f, 1.25f, f));
        et3Var.setScaleY(ol.S1(1.0f, 1.25f, f));
    }

    @Override
    public final void j() {
        f48.a(this.k0);
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity == null) {
            return;
        }
        et3 et3Var = launchActivity.y0;
        et3Var.setScaleX(1.0f);
        et3Var.setScaleY(1.0f);
    }
}
