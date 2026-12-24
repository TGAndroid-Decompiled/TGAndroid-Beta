package defpackage;

import org.telegram.ui.LaunchActivity;
public final class o98 extends n98 {
    public final p98 k0;

    public o98(p98 p98Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = p98Var;
    }

    @Override
    public final void h(float f) {
        LaunchActivity launchActivity = LaunchActivity.L1;
        if (launchActivity == null) {
            return;
        }
        gu3 gu3Var = launchActivity.y0;
        gu3Var.setScaleX(bm.V1(1.0f, 1.25f, f));
        gu3Var.setScaleY(bm.V1(1.0f, 1.25f, f));
    }

    @Override
    public final void j() {
        p98.a(this.k0);
        LaunchActivity launchActivity = LaunchActivity.L1;
        if (launchActivity == null) {
            return;
        }
        gu3 gu3Var = launchActivity.y0;
        gu3Var.setScaleX(1.0f);
        gu3Var.setScaleY(1.0f);
    }
}
