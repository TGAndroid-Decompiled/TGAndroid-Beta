package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class gu0 implements Runnable {
    public final byte a;
    public final ru0 b;
    public final TwoStepVerificationActivity c;

    public gu0(ru0 ru0Var, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = ru0Var;
        this.c = twoStepVerificationActivity;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.c;
        ru0 ru0Var = this.b;
        switch (b) {
            case 0:
                ru0Var.l0.setLoading(false);
                ru0Var.presentFragment(twoStepVerificationActivity);
                return;
            default:
                ru0Var.e0.setLoading(false);
                ru0Var.presentFragment(twoStepVerificationActivity);
                return;
        }
    }
}
