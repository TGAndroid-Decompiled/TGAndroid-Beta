package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class vt0 implements Runnable {
    public final byte a;
    public final gu0 b;
    public final TwoStepVerificationActivity c;

    public vt0(gu0 gu0Var, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = gu0Var;
        this.c = twoStepVerificationActivity;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.c;
        gu0 gu0Var = this.b;
        switch (b) {
            case 0:
                gu0Var.l0.setLoading(false);
                gu0Var.presentFragment(twoStepVerificationActivity);
                return;
            default:
                gu0Var.e0.setLoading(false);
                gu0Var.presentFragment(twoStepVerificationActivity);
                return;
        }
    }
}
