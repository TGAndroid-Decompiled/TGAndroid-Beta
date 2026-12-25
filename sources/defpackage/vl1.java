package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class vl1 implements Runnable {
    public final byte a;
    public final nm1 b;
    public final mkb c;
    public final TwoStepVerificationActivity d;

    public vl1(nm1 nm1Var, mkb mkbVar, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = nm1Var;
        this.c = mkbVar;
        this.d = twoStepVerificationActivity;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        mkb mkbVar = this.c;
        nm1 nm1Var = this.b;
        switch (b) {
            case 0:
                nm1Var.D0.setLoading(false);
                mkbVar.presentFragment(twoStepVerificationActivity);
                return;
            case 1:
                nm1Var.J0.setLoading(false);
                mkbVar.presentFragment(twoStepVerificationActivity);
                return;
            default:
                nm1Var.J0.setLoading(false);
                mkbVar.presentFragment(twoStepVerificationActivity);
                return;
        }
    }
}
