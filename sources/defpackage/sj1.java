package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class sj1 implements Runnable {
    public final byte a;
    public final kk1 b;
    public final p7b c;
    public final TwoStepVerificationActivity d;

    public sj1(kk1 kk1Var, p7b p7bVar, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = kk1Var;
        this.c = p7bVar;
        this.d = twoStepVerificationActivity;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        p7b p7bVar = this.c;
        kk1 kk1Var = this.b;
        switch (b) {
            case 0:
                kk1Var.A0.setLoading(false);
                p7bVar.presentFragment(twoStepVerificationActivity);
                return;
            case 1:
                kk1Var.G0.setLoading(false);
                p7bVar.presentFragment(twoStepVerificationActivity);
                return;
            default:
                kk1Var.G0.setLoading(false);
                p7bVar.presentFragment(twoStepVerificationActivity);
                return;
        }
    }
}
