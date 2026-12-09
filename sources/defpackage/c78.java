package defpackage;

import org.telegram.ui.LaunchActivity;
public final class c78 extends b78 {
    public final d78 k0;

    public c78(d78 d78Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = d78Var;
    }

    @Override
    public final void h(float f) {
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity == null) {
            return;
        }
        ot3 ot3Var = launchActivity.y0;
        ot3Var.setScaleX(bm.U1(1.0f, 1.25f, f));
        ot3Var.setScaleY(bm.U1(1.0f, 1.25f, f));
    }

    @Override
    public final void j() {
        d78.a(this.k0);
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity == null) {
            return;
        }
        ot3 ot3Var = launchActivity.y0;
        ot3Var.setScaleX(1.0f);
        ot3Var.setScaleY(1.0f);
    }
}
