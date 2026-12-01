package defpackage;

import org.telegram.ui.LaunchActivity;
public final class p38 extends o38 {
    public final q38 k0;

    public p38(q38 q38Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = q38Var;
    }

    @Override
    public final void h(float f) {
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity == null) {
            return;
        }
        ls3 ls3Var = launchActivity.y0;
        ls3Var.setScaleX(gl.S1(1.0f, 1.25f, f));
        ls3Var.setScaleY(gl.S1(1.0f, 1.25f, f));
    }

    @Override
    public final void j() {
        q38.a(this.k0);
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity == null) {
            return;
        }
        ls3 ls3Var = launchActivity.y0;
        ls3Var.setScaleX(1.0f);
        ls3Var.setScaleY(1.0f);
    }
}
