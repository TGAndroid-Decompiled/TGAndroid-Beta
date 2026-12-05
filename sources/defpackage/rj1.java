package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class rj1 implements Runnable {
    public final byte a;
    public final jk1 b;
    public final c9b c;
    public final TwoStepVerificationActivity d;

    public rj1(jk1 jk1Var, c9b c9bVar, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = jk1Var;
        this.c = c9bVar;
        this.d = twoStepVerificationActivity;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        c9b c9bVar = this.c;
        jk1 jk1Var = this.b;
        switch (b) {
            case 0:
                jk1Var.A0.setLoading(false);
                c9bVar.presentFragment(twoStepVerificationActivity);
                return;
            case 1:
                jk1Var.G0.setLoading(false);
                c9bVar.presentFragment(twoStepVerificationActivity);
                return;
            default:
                jk1Var.G0.setLoading(false);
                c9bVar.presentFragment(twoStepVerificationActivity);
                return;
        }
    }
}
