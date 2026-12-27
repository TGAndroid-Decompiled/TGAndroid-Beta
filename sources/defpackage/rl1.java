package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class rl1 implements Runnable {
    public final byte a;
    public final jm1 b;
    public final elb c;
    public final TwoStepVerificationActivity d;

    public rl1(jm1 jm1Var, elb elbVar, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = jm1Var;
        this.c = elbVar;
        this.d = twoStepVerificationActivity;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        elb elbVar = this.c;
        jm1 jm1Var = this.b;
        switch (b) {
            case 0:
                jm1Var.D0.setLoading(false);
                elbVar.presentFragment(twoStepVerificationActivity);
                return;
            case 1:
                jm1Var.J0.setLoading(false);
                elbVar.presentFragment(twoStepVerificationActivity);
                return;
            default:
                jm1Var.J0.setLoading(false);
                elbVar.presentFragment(twoStepVerificationActivity);
                return;
        }
    }
}
