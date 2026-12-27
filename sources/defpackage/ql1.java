package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class ql1 implements nbe {
    public final byte a;
    public final jm1 b;
    public final TwoStepVerificationActivity c;

    public ql1(jm1 jm1Var, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = jm1Var;
        this.c = twoStepVerificationActivity;
    }

    @Override
    public final void e(d4c d4cVar) {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.c;
        jm1 jm1Var = this.b;
        switch (b) {
            case 0:
                jm1Var.G(false, d4cVar, twoStepVerificationActivity);
                return;
            case 1:
                jm1Var.G(true, d4cVar, twoStepVerificationActivity);
                return;
            default:
                jm1Var.G(true, d4cVar, twoStepVerificationActivity);
                return;
        }
    }
}
