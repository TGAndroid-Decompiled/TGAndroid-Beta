package defpackage;

import org.telegram.ui.LaunchActivity;
public final class r78 extends q78 {
    public final s78 k0;

    public r78(s78 s78Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = s78Var;
    }

    @Override
    public final void h(float f) {
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (launchActivity == null) {
            return;
        }
        au3 au3Var = launchActivity.y0;
        au3Var.setScaleX(bm.U1(1.0f, 1.25f, f));
        au3Var.setScaleY(bm.U1(1.0f, 1.25f, f));
    }

    @Override
    public final void j() {
        s78.a(this.k0);
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (launchActivity == null) {
            return;
        }
        au3 au3Var = launchActivity.y0;
        au3Var.setScaleX(1.0f);
        au3Var.setScaleY(1.0f);
    }
}
