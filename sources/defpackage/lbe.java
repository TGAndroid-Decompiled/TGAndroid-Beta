package defpackage;

import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.TwoStepVerificationActivity;
public final class lbe extends ybe {
    public final TwoStepVerificationActivity k0;

    public lbe(TwoStepVerificationActivity twoStepVerificationActivity, int i, TL_account.Password password) {
        super(i, 4, password);
        this.k0 = twoStepVerificationActivity;
    }

    @Override
    public final void J0() {
        this.k0.M = true;
    }
}
