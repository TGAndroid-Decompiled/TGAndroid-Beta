package defpackage;

import org.telegram.tlgen.TLMethod_account_declinePasswordReset;
import org.telegram.ui.TwoStepVerificationActivity;
public final class a85 implements vd {
    public final byte a;
    public final TwoStepVerificationActivity b;

    public a85(TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = twoStepVerificationActivity;
    }

    @Override
    public final void u(de deVar, int i) {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.b;
        switch (b) {
            case 0:
                twoStepVerificationActivity.presentFragment(new lkc(6, null));
                return;
            case 1:
                twoStepVerificationActivity.finishFragment();
                return;
            case 2:
                twoStepVerificationActivity.getConnectionsManager().sendRequest(new TLMethod_account_declinePasswordReset(), new xjc(twoStepVerificationActivity, (byte) 0));
                return;
            case 3:
                twoStepVerificationActivity.d0();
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
