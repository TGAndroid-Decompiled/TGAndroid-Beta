package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class mt0 implements Runnable {
    public final byte a;
    public final yt0 b;
    public final TwoStepVerificationActivity c;

    public mt0(yt0 yt0Var, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = yt0Var;
        this.c = twoStepVerificationActivity;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.c;
        yt0 yt0Var = this.b;
        switch (b) {
            case 0:
                yt0Var.i0.setLoading(false);
                yt0Var.presentFragment(twoStepVerificationActivity);
                return;
            default:
                yt0Var.b0.setLoading(false);
                yt0Var.presentFragment(twoStepVerificationActivity);
                return;
        }
    }
}
