package defpackage;

import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.TwoStepVerificationActivity;
public final class o75 implements vd {
    public final byte a;
    public final TwoStepVerificationActivity b;

    public o75(TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = twoStepVerificationActivity;
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.b;
        switch (b) {
            case 0:
                twoStepVerificationActivity.presentFragment(new thc(6, null));
                return;
            case 1:
                twoStepVerificationActivity.finishFragment();
                return;
            case 2:
                twoStepVerificationActivity.getConnectionsManager().sendRequest(new TL_account.declinePasswordReset(), new fhc(twoStepVerificationActivity, (byte) 0));
                return;
            case 3:
                twoStepVerificationActivity.e0();
                return;
            case 4:
                twoStepVerificationActivity.A0();
                return;
            default:
                twoStepVerificationActivity.A0();
                return;
        }
    }
}
