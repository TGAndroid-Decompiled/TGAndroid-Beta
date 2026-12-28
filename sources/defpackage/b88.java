package defpackage;

import org.telegram.ui.LaunchActivity;
public final class b88 extends a88 {
    public final c88 n0;

    public b88(c88 c88Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.n0 = c88Var;
    }

    @Override
    public final void h(float f) {
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity == null) {
            return;
        }
        uu3 uu3Var = launchActivity.B0;
        uu3Var.setScaleX(nm.V1(1.0f, 1.25f, f));
        uu3Var.setScaleY(nm.V1(1.0f, 1.25f, f));
    }

    @Override
    public final void j() {
        c88.a(this.n0);
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity == null) {
            return;
        }
        uu3 uu3Var = launchActivity.B0;
        uu3Var.setScaleX(1.0f);
        uu3Var.setScaleY(1.0f);
    }
}
