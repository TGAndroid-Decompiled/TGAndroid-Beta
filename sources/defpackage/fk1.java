package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class fk1 implements g2f {
    public final byte a;
    public final yk1 b;
    public final TwoStepVerificationActivity c;

    public fk1(yk1 yk1Var, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = yk1Var;
        this.c = twoStepVerificationActivity;
    }

    @Override
    public final void f(y2c y2cVar) {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.c;
        yk1 yk1Var = this.b;
        switch (b) {
            case 0:
                yk1Var.G(false, y2cVar, twoStepVerificationActivity);
                return;
            case 1:
                yk1Var.G(true, y2cVar, twoStepVerificationActivity);
                return;
            default:
                yk1Var.G(true, y2cVar, twoStepVerificationActivity);
                return;
        }
    }
}
