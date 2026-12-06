package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class st0 implements Runnable {
    public final byte a;
    public final eu0 b;
    public final TwoStepVerificationActivity c;

    public st0(eu0 eu0Var, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = eu0Var;
        this.c = twoStepVerificationActivity;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.c;
        eu0 eu0Var = this.b;
        switch (b) {
            case 0:
                eu0Var.i0.setLoading(false);
                eu0Var.presentFragment(twoStepVerificationActivity);
                return;
            default:
                eu0Var.b0.setLoading(false);
                eu0Var.presentFragment(twoStepVerificationActivity);
                return;
        }
    }
}
