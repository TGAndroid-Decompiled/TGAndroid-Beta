package defpackage;

import org.telegram.tgnet.TLMethod;
import org.telegram.ui.TwoStepVerificationActivity;
public final class jd5 implements ve {
    public final byte a;
    public final TwoStepVerificationActivity b;

    public jd5(TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = twoStepVerificationActivity;
    }

    @Override
    public final void o(df dfVar, int i) {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.b;
        switch (b) {
            case 0:
                twoStepVerificationActivity.presentFragment(new ybe(6, null));
                return;
            case 1:
                twoStepVerificationActivity.finishFragment();
                return;
            case 2:
                twoStepVerificationActivity.getConnectionsManager().sendRequest(new TLMethod<>(), new hbe(twoStepVerificationActivity, (byte) 0));
                return;
            case 3:
                twoStepVerificationActivity.l0();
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
