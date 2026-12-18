package defpackage;

import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.TwoStepVerificationActivity;
public final class fc5 implements wd {
    public final byte a;
    public final TwoStepVerificationActivity b;

    public fc5(TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = twoStepVerificationActivity;
    }

    @Override
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.b;
        switch (b) {
            case 0:
                twoStepVerificationActivity.presentFragment(new mqc(6, null));
                return;
            case 1:
                twoStepVerificationActivity.finishFragment();
                return;
            case 2:
                twoStepVerificationActivity.getConnectionsManager().sendRequest(new TL_account.declinePasswordReset(), new ypc(twoStepVerificationActivity, (byte) 0));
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
