package defpackage;

import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.TwoStepVerificationActivity;
public final class q25 implements ed {
    public final byte a;
    public final TwoStepVerificationActivity b;

    public q25(TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = twoStepVerificationActivity;
    }

    @Override
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.b;
        switch (b) {
            case 0:
                twoStepVerificationActivity.presentFragment(new gac(6, null));
                return;
            case 1:
                twoStepVerificationActivity.finishFragment();
                return;
            case 2:
                twoStepVerificationActivity.getConnectionsManager().sendRequest(new TL_account.declinePasswordReset(), new j9c(twoStepVerificationActivity, (byte) 2));
                return;
            case 3:
                twoStepVerificationActivity.b0();
                return;
            case 4:
                twoStepVerificationActivity.y0();
                return;
            default:
                twoStepVerificationActivity.y0();
                return;
        }
    }
}
