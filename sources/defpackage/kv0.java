package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class kv0 implements Runnable {
    public final byte a;
    public final vv0 b;
    public final TwoStepVerificationActivity c;

    public kv0(vv0 vv0Var, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = vv0Var;
        this.c = twoStepVerificationActivity;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.c;
        vv0 vv0Var = this.b;
        switch (b) {
            case 0:
                vv0Var.l0.setLoading(false);
                vv0Var.presentFragment(twoStepVerificationActivity);
                return;
            default:
                vv0Var.e0.setLoading(false);
                vv0Var.presentFragment(twoStepVerificationActivity);
                return;
        }
    }
}
