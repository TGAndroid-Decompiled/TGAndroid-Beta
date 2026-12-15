package defpackage;

import org.telegram.ui.LaunchActivity;
public final class u78 extends t78 {
    public final v78 k0;

    public u78(v78 v78Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = v78Var;
    }

    @Override
    public final void h(float f) {
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (launchActivity == null) {
            return;
        }
        cu3 cu3Var = launchActivity.y0;
        cu3Var.setScaleX(bm.U1(1.0f, 1.25f, f));
        cu3Var.setScaleY(bm.U1(1.0f, 1.25f, f));
    }

    @Override
    public final void j() {
        v78.a(this.k0);
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (launchActivity == null) {
            return;
        }
        cu3 cu3Var = launchActivity.y0;
        cu3Var.setScaleX(1.0f);
        cu3Var.setScaleY(1.0f);
    }
}
