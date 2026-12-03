package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class rj1 implements Runnable {
    public final byte a;
    public final jk1 b;
    public final o7b c;
    public final TwoStepVerificationActivity d;

    public rj1(jk1 jk1Var, o7b o7bVar, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = jk1Var;
        this.c = o7bVar;
        this.d = twoStepVerificationActivity;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        o7b o7bVar = this.c;
        jk1 jk1Var = this.b;
        switch (b) {
            case 0:
                jk1Var.A0.setLoading(false);
                o7bVar.presentFragment(twoStepVerificationActivity);
                return;
            case 1:
                jk1Var.G0.setLoading(false);
                o7bVar.presentFragment(twoStepVerificationActivity);
                return;
            default:
                jk1Var.G0.setLoading(false);
                o7bVar.presentFragment(twoStepVerificationActivity);
                return;
        }
    }
}
