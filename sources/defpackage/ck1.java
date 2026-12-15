package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class ck1 implements Runnable {
    public final byte a;
    public final vk1 b;
    public final tbb c;
    public final TwoStepVerificationActivity d;

    public ck1(vk1 vk1Var, tbb tbbVar, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = vk1Var;
        this.c = tbbVar;
        this.d = twoStepVerificationActivity;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        tbb tbbVar = this.c;
        vk1 vk1Var = this.b;
        switch (b) {
            case 0:
                vk1Var.A0.setLoading(false);
                tbbVar.presentFragment(twoStepVerificationActivity);
                return;
            case 1:
                vk1Var.G0.setLoading(false);
                tbbVar.presentFragment(twoStepVerificationActivity);
                return;
            default:
                vk1Var.G0.setLoading(false);
                tbbVar.presentFragment(twoStepVerificationActivity);
                return;
        }
    }
}
