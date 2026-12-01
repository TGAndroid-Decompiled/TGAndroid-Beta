package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class ej1 implements Runnable {
    public final byte a;
    public final wj1 b;
    public final v6b c;
    public final TwoStepVerificationActivity d;

    public ej1(wj1 wj1Var, v6b v6bVar, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = wj1Var;
        this.c = v6bVar;
        this.d = twoStepVerificationActivity;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        v6b v6bVar = this.c;
        wj1 wj1Var = this.b;
        switch (b) {
            case 0:
                wj1Var.A0.setLoading(false);
                v6bVar.presentFragment(twoStepVerificationActivity);
                return;
            case 1:
                wj1Var.G0.setLoading(false);
                v6bVar.presentFragment(twoStepVerificationActivity);
                return;
            default:
                wj1Var.G0.setLoading(false);
                v6bVar.presentFragment(twoStepVerificationActivity);
                return;
        }
    }
}
