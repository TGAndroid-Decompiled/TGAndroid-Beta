package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class gv0 implements Runnable {
    public final byte a;
    public final rv0 b;
    public final TwoStepVerificationActivity c;

    public gv0(rv0 rv0Var, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = rv0Var;
        this.c = twoStepVerificationActivity;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.c;
        rv0 rv0Var = this.b;
        switch (b) {
            case 0:
                rv0Var.l0.setLoading(false);
                rv0Var.presentFragment(twoStepVerificationActivity);
                return;
            default:
                rv0Var.e0.setLoading(false);
                rv0Var.presentFragment(twoStepVerificationActivity);
                return;
        }
    }
}
