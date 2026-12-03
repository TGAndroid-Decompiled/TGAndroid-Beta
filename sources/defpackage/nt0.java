package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class nt0 implements Runnable {
    public final byte a;
    public final zt0 b;
    public final TwoStepVerificationActivity c;

    public nt0(zt0 zt0Var, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = zt0Var;
        this.c = twoStepVerificationActivity;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.c;
        zt0 zt0Var = this.b;
        switch (b) {
            case 0:
                zt0Var.i0.setLoading(false);
                zt0Var.presentFragment(twoStepVerificationActivity);
                return;
            default:
                zt0Var.b0.setLoading(false);
                zt0Var.presentFragment(twoStepVerificationActivity);
                return;
        }
    }
}
