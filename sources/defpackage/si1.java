package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class si1 implements Runnable {
    public final byte a;
    public final kj1 b;
    public final q5b c;
    public final TwoStepVerificationActivity d;

    public si1(kj1 kj1Var, q5b q5bVar, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = kj1Var;
        this.c = q5bVar;
        this.d = twoStepVerificationActivity;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        q5b q5bVar = this.c;
        kj1 kj1Var = this.b;
        switch (b) {
            case 0:
                kj1Var.A0.setLoading(false);
                q5bVar.presentFragment(twoStepVerificationActivity);
                return;
            case 1:
                kj1Var.G0.setLoading(false);
                q5bVar.presentFragment(twoStepVerificationActivity);
                return;
            default:
                kj1Var.G0.setLoading(false);
                q5bVar.presentFragment(twoStepVerificationActivity);
                return;
        }
    }
}
