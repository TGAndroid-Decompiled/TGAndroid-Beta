package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class bk1 implements chc {
    public final byte a;
    public final vk1 b;
    public final TwoStepVerificationActivity c;

    public bk1(vk1 vk1Var, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = vk1Var;
        this.c = twoStepVerificationActivity;
    }

    @Override
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.c;
        vk1 vk1Var = this.b;
        switch (b) {
            case 0:
                vk1Var.G(false, tL_inputCheckPasswordSRP, twoStepVerificationActivity);
                return;
            case 1:
                vk1Var.G(true, tL_inputCheckPasswordSRP, twoStepVerificationActivity);
                return;
            default:
                vk1Var.G(true, tL_inputCheckPasswordSRP, twoStepVerificationActivity);
                return;
        }
    }
}
