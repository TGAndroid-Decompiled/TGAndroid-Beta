package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class gk1 implements Runnable {
    public final byte a;
    public final yk1 b;
    public final z9b c;
    public final TwoStepVerificationActivity d;

    public gk1(yk1 yk1Var, z9b z9bVar, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = yk1Var;
        this.c = z9bVar;
        this.d = twoStepVerificationActivity;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        z9b z9bVar = this.c;
        yk1 yk1Var = this.b;
        switch (b) {
            case 0:
                yk1Var.D0.setLoading(false);
                z9bVar.presentFragment(twoStepVerificationActivity);
                return;
            case 1:
                yk1Var.J0.setLoading(false);
                z9bVar.presentFragment(twoStepVerificationActivity);
                return;
            default:
                yk1Var.J0.setLoading(false);
                z9bVar.presentFragment(twoStepVerificationActivity);
                return;
        }
    }
}
