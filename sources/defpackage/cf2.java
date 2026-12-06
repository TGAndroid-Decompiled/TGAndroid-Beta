package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class cf2 implements td, ch7, ak7 {
    public final byte a;
    public final lf2 b;

    public cf2(lf2 lf2Var, byte b) {
        this.a = b;
        this.b = lf2Var;
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        byte b = this.a;
        lf2 lf2Var = this.b;
        switch (b) {
            case 2:
                lf2Var.q0(false);
                return true;
            case 3:
                lf2Var.q0(false);
                return true;
            default:
                return lf2Var.n0(tL_error);
        }
    }

    @Override
    public final void r(wd wdVar, int i) {
        TLRPC.TL_chatAdminRights e0;
        byte b = this.a;
        lf2 lf2Var = this.b;
        switch (b) {
            case 0:
                lf2Var.o0(true);
                return;
            case 1:
                lf2 lf2Var2 = this.b;
                lf2Var2.q0(true);
                ef2 ef2Var = new ef2(lf2Var2, (byte) 0);
                if (!lf2Var2.L && !lf2Var2.M) {
                    lf2Var2.getMessagesController().k(lf2Var2.x.id, lf2Var2.w, lf2Var2.Z0, lf2Var2, true, ef2Var, new cf2(lf2Var2, (byte) 3));
                    return;
                }
                qh7 messagesController = lf2Var2.getMessagesController();
                long j = lf2Var2.x.id;
                TLRPC.User user = lf2Var2.w;
                if (lf2Var2.L) {
                    e0 = lf2Var2.N;
                } else {
                    e0 = lf2.e0(false);
                }
                messagesController.e5(j, user, e0, lf2Var2.T, false, lf2Var2, lf2Var2.a1, lf2Var2.L, lf2Var2.Z0, ef2Var, new cf2(lf2Var2, (byte) 2));
                return;
            case 2:
            case 3:
            default:
                lf2Var.getClass();
                lf2Var.presentFragment(new lfc(6, null));
                return;
            case 4:
                lf2Var.finishFragment();
                return;
            case 5:
                lf2Var.getClass();
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                j92 j92Var = new j92(lf2Var, twoStepVerificationActivity, (byte) 5);
                twoStepVerificationActivity.a0 = (byte) 0;
                twoStepVerificationActivity.c0 = j92Var;
                lf2Var.presentFragment(twoStepVerificationActivity);
                return;
        }
    }

    @Override
    public final void run(long j) {
        this.b.m0(j);
    }
}
