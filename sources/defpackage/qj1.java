package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class qj1 implements Runnable {
    public final byte a;
    public final jk1 b;
    public final q4b c;
    public final TwoStepVerificationActivity d;

    public qj1(jk1 jk1Var, q4b q4bVar, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = jk1Var;
        this.c = q4bVar;
        this.d = twoStepVerificationActivity;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        q4b q4bVar = this.c;
        jk1 jk1Var = this.b;
        switch (b) {
            case 0:
                jk1Var.A0.setLoading(false);
                q4bVar.presentFragment(twoStepVerificationActivity);
                return;
            case 1:
                jk1Var.G0.setLoading(false);
                q4bVar.presentFragment(twoStepVerificationActivity);
                return;
            default:
                jk1Var.G0.setLoading(false);
                q4bVar.presentFragment(twoStepVerificationActivity);
                return;
        }
    }
}
