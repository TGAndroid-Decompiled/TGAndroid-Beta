package defpackage;

import org.telegram.ui.LaunchActivity;
public final class bg8 extends ag8 {
    public final cg8 n0;

    public bg8(cg8 cg8Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.n0 = cg8Var;
    }

    @Override
    public final void h(float f) {
        LaunchActivity launchActivity = LaunchActivity.O1;
        if (launchActivity == null) {
            return;
        }
        by3 by3Var = launchActivity.B0;
        by3Var.setScaleX(cn.V1(1.0f, 1.25f, f));
        by3Var.setScaleY(cn.V1(1.0f, 1.25f, f));
    }

    @Override
    public final void j() {
        cg8.a(this.n0);
        LaunchActivity launchActivity = LaunchActivity.O1;
        if (launchActivity == null) {
            return;
        }
        by3 by3Var = launchActivity.B0;
        by3Var.setScaleX(1.0f);
        by3Var.setScaleY(1.0f);
    }
}
