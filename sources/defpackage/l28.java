package defpackage;

import org.telegram.ui.LaunchActivity;
public final class l28 extends k28 {
    public final m28 k0;

    public l28(m28 m28Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = m28Var;
    }

    @Override
    public final void h(float f) {
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity == null) {
            return;
        }
        qr3 qr3Var = launchActivity.y0;
        qr3Var.setScaleX(hl.S1(1.0f, 1.25f, f));
        qr3Var.setScaleY(hl.S1(1.0f, 1.25f, f));
    }

    @Override
    public final void j() {
        m28.a(this.k0);
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity == null) {
            return;
        }
        qr3 qr3Var = launchActivity.y0;
        qr3Var.setScaleX(1.0f);
        qr3Var.setScaleY(1.0f);
    }
}
