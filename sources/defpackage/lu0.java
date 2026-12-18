package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class lu0 implements Runnable {
    public final byte a;
    public final xu0 b;
    public final TwoStepVerificationActivity c;

    public lu0(xu0 xu0Var, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = xu0Var;
        this.c = twoStepVerificationActivity;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.c;
        xu0 xu0Var = this.b;
        switch (b) {
            case 0:
                xu0Var.l0.setLoading(false);
                xu0Var.presentFragment(twoStepVerificationActivity);
                return;
            default:
                xu0Var.e0.setLoading(false);
                xu0Var.presentFragment(twoStepVerificationActivity);
                return;
        }
    }
}
