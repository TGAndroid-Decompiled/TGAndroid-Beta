package defpackage;

import org.telegram.ui.LaunchActivity;
public final class o58 extends n58 {
    public final p58 k0;

    public o58(p58 p58Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = p58Var;
    }

    @Override
    public final void h(float f) {
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity == null) {
            return;
        }
        gt3 gt3Var = launchActivity.y0;
        gt3Var.setScaleX(pl.T1(1.0f, 1.25f, f));
        gt3Var.setScaleY(pl.T1(1.0f, 1.25f, f));
    }

    @Override
    public final void j() {
        p58.a(this.k0);
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity == null) {
            return;
        }
        gt3 gt3Var = launchActivity.y0;
        gt3Var.setScaleX(1.0f);
        gt3Var.setScaleY(1.0f);
    }
}
