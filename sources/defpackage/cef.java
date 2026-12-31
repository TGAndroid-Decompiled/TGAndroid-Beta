package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class cef extends nef {
    public final TwoStepVerificationActivity k0;

    public cef(TwoStepVerificationActivity twoStepVerificationActivity, int i, led ledVar) {
        super(i, 4, ledVar);
        this.k0 = twoStepVerificationActivity;
    }

    @Override
    public final void J0() {
        this.k0.M = true;
    }
}
