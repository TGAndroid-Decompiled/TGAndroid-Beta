package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class lv0 implements Runnable {
    public final byte a;
    public final wv0 b;
    public final TwoStepVerificationActivity c;

    public lv0(wv0 wv0Var, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = wv0Var;
        this.c = twoStepVerificationActivity;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.c;
        wv0 wv0Var = this.b;
        switch (b) {
            case 0:
                wv0Var.l0.setLoading(false);
                wv0Var.presentFragment(twoStepVerificationActivity);
                return;
            default:
                wv0Var.e0.setLoading(false);
                wv0Var.presentFragment(twoStepVerificationActivity);
                return;
        }
    }
}
