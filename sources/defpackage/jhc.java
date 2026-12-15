package defpackage;

import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.TwoStepVerificationActivity;
public final class jhc extends vhc {
    public final TwoStepVerificationActivity h0;

    public jhc(TwoStepVerificationActivity twoStepVerificationActivity, int i, TL_account.Password password) {
        super(i, 4, password);
        this.h0 = twoStepVerificationActivity;
    }

    @Override
    public final void C0() {
        this.h0.J = true;
    }
}
