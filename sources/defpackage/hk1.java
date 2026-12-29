package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class hk1 implements Runnable {
    public final byte a;
    public final zk1 b;
    public final sbb c;
    public final TwoStepVerificationActivity d;

    public hk1(zk1 zk1Var, sbb sbbVar, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = zk1Var;
        this.c = sbbVar;
        this.d = twoStepVerificationActivity;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        sbb sbbVar = this.c;
        zk1 zk1Var = this.b;
        switch (b) {
            case 0:
                zk1Var.D0.setLoading(false);
                sbbVar.presentFragment(twoStepVerificationActivity);
                return;
            case 1:
                zk1Var.J0.setLoading(false);
                sbbVar.presentFragment(twoStepVerificationActivity);
                return;
            default:
                zk1Var.J0.setLoading(false);
                sbbVar.presentFragment(twoStepVerificationActivity);
                return;
        }
    }
}
