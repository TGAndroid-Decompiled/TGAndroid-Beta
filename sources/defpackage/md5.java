package defpackage;

import org.telegram.tlgen.TLMethod_account_declinePasswordReset;
import org.telegram.ui.TwoStepVerificationActivity;
public final class md5 implements we {
    public final byte a;
    public final TwoStepVerificationActivity b;

    public md5(TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = twoStepVerificationActivity;
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.b;
        switch (b) {
            case 0:
                twoStepVerificationActivity.presentFragment(new lrc(6, null));
                return;
            case 1:
                twoStepVerificationActivity.finishFragment();
                return;
            case 2:
                twoStepVerificationActivity.getConnectionsManager().sendRequest(new TLMethod_account_declinePasswordReset(), new uqc(twoStepVerificationActivity, (byte) 0));
                return;
            case 3:
                twoStepVerificationActivity.k0();
                return;
            case 4:
                twoStepVerificationActivity.H0();
                return;
            default:
                twoStepVerificationActivity.H0();
                return;
        }
    }
}
