package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class cf2 implements re, ti7, rl7 {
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
                lf2Var.y0(false);
                return true;
            case 3:
                lf2Var.y0(false);
                return true;
            default:
                return lf2Var.v0(tL_error);
        }
    }

    @Override
    public final void run(long j) {
        this.b.u0(j);
    }

    @Override
    public final void u(ze zeVar, int i) {
        TLRPC.TL_chatAdminRights m0;
        byte b = this.a;
        lf2 lf2Var = this.b;
        switch (b) {
            case 0:
                lf2Var.w0(true);
                return;
            case 1:
                lf2 lf2Var2 = this.b;
                lf2Var2.y0(true);
                ef2 ef2Var = new ef2(lf2Var2, (byte) 0);
                if (!lf2Var2.O && !lf2Var2.P) {
                    lf2Var2.getMessagesController().k(lf2Var2.x.id, lf2Var2.w, lf2Var2.c1, lf2Var2, true, ef2Var, new cf2(lf2Var2, (byte) 3));
                    return;
                }
                gj7 messagesController = lf2Var2.getMessagesController();
                long j = lf2Var2.x.id;
                qzc qzcVar = lf2Var2.w;
                if (lf2Var2.O) {
                    m0 = lf2Var2.Q;
                } else {
                    m0 = lf2.m0(false);
                }
                messagesController.k5(j, qzcVar, m0, lf2Var2.W, false, lf2Var2, lf2Var2.d1, lf2Var2.O, lf2Var2.c1, ef2Var, new cf2(lf2Var2, (byte) 2));
                return;
            case 2:
            case 3:
            default:
                lf2Var.getClass();
                lf2Var.presentFragment(new q2f(6, null));
                return;
            case 4:
                lf2Var.finishFragment();
                return;
            case 5:
                lf2Var.getClass();
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                e92 e92Var = new e92(lf2Var, twoStepVerificationActivity, (byte) 5);
                twoStepVerificationActivity.c0 = (byte) 0;
                twoStepVerificationActivity.e0 = e92Var;
                lf2Var.presentFragment(twoStepVerificationActivity);
                return;
        }
    }
}
