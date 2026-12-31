package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class oj1 implements def {
    public final byte a;
    public final gk1 b;
    public final TwoStepVerificationActivity c;

    public oj1(gk1 gk1Var, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = gk1Var;
        this.c = twoStepVerificationActivity;
    }

    @Override
    public final void f(t0c t0cVar) {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.c;
        gk1 gk1Var = this.b;
        switch (b) {
            case 0:
                gk1Var.G(false, t0cVar, twoStepVerificationActivity);
                return;
            case 1:
                gk1Var.G(true, t0cVar, twoStepVerificationActivity);
                return;
            default:
                gk1Var.G(true, t0cVar, twoStepVerificationActivity);
                return;
        }
    }
}
