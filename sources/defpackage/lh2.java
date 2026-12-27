package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class lh2 implements ve, wp7, us7 {
    public final byte a;
    public final uh2 b;

    public lh2(uh2 uh2Var, byte b) {
        this.a = b;
        this.b = uh2Var;
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        byte b = this.a;
        uh2 uh2Var = this.b;
        switch (b) {
            case 2:
                uh2Var.y0(false);
                return true;
            case 3:
                uh2Var.y0(false);
                return true;
            default:
                return uh2Var.v0(tL_error);
        }
    }

    @Override
    public final void o(df dfVar, int i) {
        TLRPC.TL_chatAdminRights m0;
        byte b = this.a;
        uh2 uh2Var = this.b;
        switch (b) {
            case 0:
                uh2Var.w0(true);
                return;
            case 1:
                uh2 uh2Var2 = this.b;
                uh2Var2.y0(true);
                nh2 nh2Var = new nh2(uh2Var2, (byte) 0);
                if (!uh2Var2.O && !uh2Var2.P) {
                    uh2Var2.getMessagesController().k(uh2Var2.x.id, uh2Var2.w, uh2Var2.c1, uh2Var2, true, nh2Var, new lh2(uh2Var2, (byte) 3));
                    return;
                }
                kq7 messagesController = uh2Var2.getMessagesController();
                long j = uh2Var2.x.id;
                TLRPC.User user = uh2Var2.w;
                if (uh2Var2.O) {
                    m0 = uh2Var2.Q;
                } else {
                    m0 = uh2.m0(false);
                }
                messagesController.k5(j, user, m0, uh2Var2.W, false, uh2Var2, uh2Var2.d1, uh2Var2.O, uh2Var2.c1, nh2Var, new lh2(uh2Var2, (byte) 2));
                return;
            case 2:
            case 3:
            default:
                uh2Var.getClass();
                uh2Var.presentFragment(new ybe(6, null));
                return;
            case 4:
                uh2Var.finishFragment();
                return;
            case 5:
                uh2Var.getClass();
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                eb2 eb2Var = new eb2(uh2Var, twoStepVerificationActivity, (byte) 5);
                twoStepVerificationActivity.c0 = (byte) 0;
                twoStepVerificationActivity.e0 = eb2Var;
                uh2Var.presentFragment(twoStepVerificationActivity);
                return;
        }
    }

    @Override
    public final void run(long j) {
        this.b.u0(j);
    }
}
