package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class pj1 implements Runnable {
    public final byte a;
    public final gk1 b;
    public final t4b c;
    public final TwoStepVerificationActivity d;

    public pj1(gk1 gk1Var, t4b t4bVar, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = gk1Var;
        this.c = t4bVar;
        this.d = twoStepVerificationActivity;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        t4b t4bVar = this.c;
        gk1 gk1Var = this.b;
        switch (b) {
            case 0:
                gk1Var.D0.setLoading(false);
                t4bVar.presentFragment(twoStepVerificationActivity);
                return;
            case 1:
                gk1Var.J0.setLoading(false);
                t4bVar.presentFragment(twoStepVerificationActivity);
                return;
            default:
                gk1Var.J0.setLoading(false);
                t4bVar.presentFragment(twoStepVerificationActivity);
                return;
        }
    }
}
