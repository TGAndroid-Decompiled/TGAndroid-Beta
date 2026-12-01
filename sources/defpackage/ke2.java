package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class ke2 implements ed, rf7, qi7 {
    public final byte a;
    public final te2 b;

    public ke2(te2 te2Var, byte b) {
        this.a = b;
        this.b = te2Var;
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        byte b = this.a;
        te2 te2Var = this.b;
        switch (b) {
            case 2:
                te2Var.p0(false);
                return true;
            case 3:
                te2Var.p0(false);
                return true;
            default:
                return te2Var.m0(tL_error);
        }
    }

    @Override
    public final void r(hd hdVar, int i) {
        TLRPC.TL_chatAdminRights d0;
        byte b = this.a;
        te2 te2Var = this.b;
        switch (b) {
            case 0:
                te2Var.n0(true);
                return;
            case 1:
                te2 te2Var2 = this.b;
                te2Var2.p0(true);
                me2 me2Var = new me2(te2Var2, (byte) 0);
                if (!te2Var2.L && !te2Var2.M) {
                    te2Var2.getMessagesController().k(te2Var2.x.id, te2Var2.w, te2Var2.Z0, te2Var2, true, me2Var, new ke2(te2Var2, (byte) 3));
                    return;
                }
                fg7 messagesController = te2Var2.getMessagesController();
                long j = te2Var2.x.id;
                TLRPC.User user = te2Var2.w;
                if (te2Var2.L) {
                    d0 = te2Var2.N;
                } else {
                    d0 = te2.d0(false);
                }
                messagesController.d5(j, user, d0, te2Var2.T, false, te2Var2, te2Var2.a1, te2Var2.L, te2Var2.Z0, me2Var, new ke2(te2Var2, (byte) 2));
                return;
            case 2:
            case 3:
            default:
                te2Var.getClass();
                te2Var.presentFragment(new scc(6, null));
                return;
            case 4:
                te2Var.finishFragment();
                return;
            case 5:
                te2Var.getClass();
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                r82 r82Var = new r82(te2Var, twoStepVerificationActivity, (byte) 5);
                twoStepVerificationActivity.a0 = (byte) 0;
                twoStepVerificationActivity.c0 = r82Var;
                te2Var.presentFragment(twoStepVerificationActivity);
                return;
        }
    }

    @Override
    public final void run(long j) {
        this.b.l0(j);
    }
}
