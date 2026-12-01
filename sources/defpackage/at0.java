package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class at0 implements Runnable {
    public final byte a;
    public final mt0 b;
    public final TwoStepVerificationActivity c;

    public at0(mt0 mt0Var, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = mt0Var;
        this.c = twoStepVerificationActivity;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.c;
        mt0 mt0Var = this.b;
        switch (b) {
            case 0:
                mt0Var.i0.setLoading(false);
                mt0Var.presentFragment(twoStepVerificationActivity);
                return;
            default:
                mt0Var.b0.setLoading(false);
                mt0Var.presentFragment(twoStepVerificationActivity);
                return;
        }
    }
}
