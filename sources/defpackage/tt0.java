package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class tt0 implements Runnable {
    public final byte a;
    public final fu0 b;
    public final TwoStepVerificationActivity c;

    public tt0(fu0 fu0Var, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = fu0Var;
        this.c = twoStepVerificationActivity;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.c;
        fu0 fu0Var = this.b;
        switch (b) {
            case 0:
                fu0Var.i0.setLoading(false);
                fu0Var.presentFragment(twoStepVerificationActivity);
                return;
            default:
                fu0Var.b0.setLoading(false);
                fu0Var.presentFragment(twoStepVerificationActivity);
                return;
        }
    }
}
