package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class gf2 implements vd, ji7, gl7 {
    public final byte a;
    public final pf2 b;

    public gf2(pf2 pf2Var, byte b) {
        this.a = b;
        this.b = pf2Var;
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        byte b = this.a;
        pf2 pf2Var = this.b;
        switch (b) {
            case 2:
                pf2Var.q0(false);
                return true;
            case 3:
                pf2Var.q0(false);
                return true;
            default:
                return pf2Var.n0(tL_error);
        }
    }

    @Override
    public final void m(de deVar, int i) {
        TLRPC.TL_chatAdminRights e0;
        byte b = this.a;
        pf2 pf2Var = this.b;
        switch (b) {
            case 0:
                pf2Var.o0(true);
                return;
            case 1:
                pf2 pf2Var2 = this.b;
                pf2Var2.q0(true);
                if2 if2Var = new if2(pf2Var2, (byte) 0);
                if (!pf2Var2.L && !pf2Var2.M) {
                    pf2Var2.getMessagesController().k(pf2Var2.x.id, pf2Var2.w, pf2Var2.Z0, pf2Var2, true, if2Var, new gf2(pf2Var2, (byte) 3));
                    return;
                }
                xi7 messagesController = pf2Var2.getMessagesController();
                long j = pf2Var2.x.id;
                TLRPC.User user = pf2Var2.w;
                if (pf2Var2.L) {
                    e0 = pf2Var2.N;
                } else {
                    e0 = pf2.e0(false);
                }
                messagesController.e5(j, user, e0, pf2Var2.T, false, pf2Var2, pf2Var2.a1, pf2Var2.L, pf2Var2.Z0, if2Var, new gf2(pf2Var2, (byte) 2));
                return;
            case 2:
            case 3:
            default:
                pf2Var.getClass();
                pf2Var.presentFragment(new fgc(6, null));
                return;
            case 4:
                pf2Var.finishFragment();
                return;
            case 5:
                pf2Var.getClass();
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                n92 n92Var = new n92(pf2Var, twoStepVerificationActivity, (byte) 5);
                twoStepVerificationActivity.a0 = (byte) 0;
                twoStepVerificationActivity.c0 = n92Var;
                pf2Var.presentFragment(twoStepVerificationActivity);
                return;
        }
    }

    @Override
    public final void run(long j) {
        this.b.m0(j);
    }
}
