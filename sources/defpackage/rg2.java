package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class rg2 implements wd, qo7, mr7 {
    public final byte a;
    public final ah2 b;

    public rg2(ah2 ah2Var, byte b) {
        this.a = b;
        this.b = ah2Var;
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        byte b = this.a;
        ah2 ah2Var = this.b;
        switch (b) {
            case 2:
                ah2Var.x0(false);
                return true;
            case 3:
                ah2Var.x0(false);
                return true;
            default:
                return ah2Var.u0(tL_error);
        }
    }

    @Override
    public final void p(ee eeVar, int i) {
        TLRPC.TL_chatAdminRights l0;
        byte b = this.a;
        ah2 ah2Var = this.b;
        switch (b) {
            case 0:
                ah2Var.v0(true);
                return;
            case 1:
                ah2 ah2Var2 = this.b;
                ah2Var2.x0(true);
                tg2 tg2Var = new tg2(ah2Var2, (byte) 0);
                if (!ah2Var2.O && !ah2Var2.P) {
                    ah2Var2.getMessagesController().k(ah2Var2.x.id, ah2Var2.w, ah2Var2.c1, ah2Var2, true, tg2Var, new rg2(ah2Var2, (byte) 3));
                    return;
                }
                ep7 messagesController = ah2Var2.getMessagesController();
                long j = ah2Var2.x.id;
                TLRPC.User user = ah2Var2.w;
                if (ah2Var2.O) {
                    l0 = ah2Var2.Q;
                } else {
                    l0 = ah2.l0(false);
                }
                messagesController.e5(j, user, l0, ah2Var2.W, false, ah2Var2, ah2Var2.d1, ah2Var2.O, ah2Var2.c1, tg2Var, new rg2(ah2Var2, (byte) 2));
                return;
            case 2:
            case 3:
            default:
                ah2Var.getClass();
                ah2Var.presentFragment(new mqc(6, null));
                return;
            case 4:
                ah2Var.finishFragment();
                return;
            case 5:
                ah2Var.getClass();
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                oa2 oa2Var = new oa2(ah2Var, twoStepVerificationActivity, (byte) 5);
                twoStepVerificationActivity.c0 = (byte) 0;
                twoStepVerificationActivity.e0 = oa2Var;
                ah2Var.presentFragment(twoStepVerificationActivity);
                return;
        }
    }

    @Override
    public final void run(long j) {
        this.b.t0(j);
    }
}
