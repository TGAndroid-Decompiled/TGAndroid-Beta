package defpackage;

import org.telegram.ui.LaunchActivity;
public final class p18 extends o18 {
    public final q18 k0;

    public p18(q18 q18Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = q18Var;
    }

    @Override
    public final void h(float f) {
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity == null) {
            return;
        }
        ls3 ls3Var = launchActivity.y0;
        ls3Var.setScaleX(hm.R1(1.0f, 1.25f, f));
        ls3Var.setScaleY(hm.R1(1.0f, 1.25f, f));
    }

    @Override
    public final void j() {
        q18.a(this.k0);
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity == null) {
            return;
        }
        ls3 ls3Var = launchActivity.y0;
        ls3Var.setScaleX(1.0f);
        ls3Var.setScaleY(1.0f);
    }
}
