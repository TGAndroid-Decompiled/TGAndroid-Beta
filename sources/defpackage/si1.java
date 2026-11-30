package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class si1 implements Runnable {
    public final byte a;
    public final kj1 b;
    public final k4b c;
    public final TwoStepVerificationActivity d;

    public si1(kj1 kj1Var, k4b k4bVar, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = kj1Var;
        this.c = k4bVar;
        this.d = twoStepVerificationActivity;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        k4b k4bVar = this.c;
        kj1 kj1Var = this.b;
        switch (b) {
            case 0:
                kj1Var.A0.setLoading(false);
                k4bVar.presentFragment(twoStepVerificationActivity);
                return;
            case 1:
                kj1Var.G0.setLoading(false);
                k4bVar.presentFragment(twoStepVerificationActivity);
                return;
            default:
                kj1Var.G0.setLoading(false);
                k4bVar.presentFragment(twoStepVerificationActivity);
                return;
        }
    }
}
