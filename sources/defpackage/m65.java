package defpackage;

import org.telegram.tgnet.TLMethod;
import org.telegram.ui.TwoStepVerificationActivity;
public final class m65 implements te {
    public final byte a;
    public final TwoStepVerificationActivity b;

    public m65(TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = twoStepVerificationActivity;
    }

    @Override
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.b;
        switch (b) {
            case 0:
                twoStepVerificationActivity.presentFragment(new nef(6, null));
                return;
            case 1:
                twoStepVerificationActivity.finishFragment();
                return;
            case 2:
                twoStepVerificationActivity.getConnectionsManager().sendRequest(new TLMethod<>(), new ydf(twoStepVerificationActivity, (byte) 0));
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
