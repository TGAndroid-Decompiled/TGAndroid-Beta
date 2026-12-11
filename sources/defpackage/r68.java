package defpackage;

import org.telegram.ui.LaunchActivity;
public final class r68 extends q68 {
    public final s68 k0;

    public r68(s68 s68Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = s68Var;
    }

    @Override
    public final void h(float f) {
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (launchActivity == null) {
            return;
        }
        mt3 mt3Var = launchActivity.y0;
        mt3Var.setScaleX(am.U1(1.0f, 1.25f, f));
        mt3Var.setScaleY(am.U1(1.0f, 1.25f, f));
    }

    @Override
    public final void j() {
        s68.a(this.k0);
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (launchActivity == null) {
            return;
        }
        mt3 mt3Var = launchActivity.y0;
        mt3Var.setScaleX(1.0f);
        mt3Var.setScaleY(1.0f);
    }
}
