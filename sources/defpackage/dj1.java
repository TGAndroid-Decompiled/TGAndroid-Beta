package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class dj1 implements ecc {
    public final byte a;
    public final wj1 b;
    public final TwoStepVerificationActivity c;

    public dj1(wj1 wj1Var, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = wj1Var;
        this.c = twoStepVerificationActivity;
    }

    @Override
    public final void g(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.c;
        wj1 wj1Var = this.b;
        switch (b) {
            case 0:
                wj1Var.G(false, tL_inputCheckPasswordSRP, twoStepVerificationActivity);
                return;
            case 1:
                wj1Var.G(true, tL_inputCheckPasswordSRP, twoStepVerificationActivity);
                return;
            default:
                wj1Var.G(true, tL_inputCheckPasswordSRP, twoStepVerificationActivity);
                return;
        }
    }
}
