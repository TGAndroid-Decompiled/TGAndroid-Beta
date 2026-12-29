package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class gk1 implements y5f {
    public final byte a;
    public final zk1 b;
    public final TwoStepVerificationActivity c;

    public gk1(zk1 zk1Var, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = zk1Var;
        this.c = twoStepVerificationActivity;
    }

    @Override
    public final void f(p5c p5cVar) {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.c;
        zk1 zk1Var = this.b;
        switch (b) {
            case 0:
                zk1Var.G(false, p5cVar, twoStepVerificationActivity);
                return;
            case 1:
                zk1Var.G(true, p5cVar, twoStepVerificationActivity);
                return;
            default:
                zk1Var.G(true, p5cVar, twoStepVerificationActivity);
                return;
        }
    }
}
