package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class ne2 implements fe, ke7, ih7 {
    public final byte a;
    public final we2 b;

    public ne2(we2 we2Var, byte b) {
        this.a = b;
        this.b = we2Var;
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        byte b = this.a;
        we2 we2Var = this.b;
        switch (b) {
            case 2:
                we2Var.q0(false);
                return true;
            case 3:
                we2Var.q0(false);
                return true;
            default:
                return we2Var.n0(tL_error);
        }
    }

    @Override
    public final void run(long j) {
        this.b.m0(j);
    }

    @Override
    public final void v(ie ieVar, int i) {
        TLRPC.TL_chatAdminRights e0;
        byte b = this.a;
        we2 we2Var = this.b;
        switch (b) {
            case 0:
                we2Var.o0(true);
                return;
            case 1:
                we2 we2Var2 = this.b;
                we2Var2.q0(true);
                pe2 pe2Var = new pe2(we2Var2, (byte) 0);
                if (!we2Var2.L && !we2Var2.M) {
                    we2Var2.getMessagesController().k(we2Var2.x.id, we2Var2.w, we2Var2.Z0, we2Var2, true, pe2Var, new ne2(we2Var2, (byte) 3));
                    return;
                }
                ye7 messagesController = we2Var2.getMessagesController();
                long j = we2Var2.x.id;
                TLRPC.User user = we2Var2.w;
                if (we2Var2.L) {
                    e0 = we2Var2.N;
                } else {
                    e0 = we2.e0(false);
                }
                messagesController.e5(j, user, e0, we2Var2.T, false, we2Var2, we2Var2.a1, we2Var2.L, we2Var2.Z0, pe2Var, new ne2(we2Var2, (byte) 2));
                return;
            case 2:
            case 3:
            default:
                we2Var.getClass();
                we2Var.presentFragment(new rac(6, null));
                return;
            case 4:
                we2Var.finishFragment();
                return;
            case 5:
                we2Var.getClass();
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                t82 t82Var = new t82(we2Var, twoStepVerificationActivity, (byte) 5);
                twoStepVerificationActivity.a0 = (byte) 0;
                twoStepVerificationActivity.c0 = t82Var;
                we2Var.presentFragment(twoStepVerificationActivity);
                return;
        }
    }
}
