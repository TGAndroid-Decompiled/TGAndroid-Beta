package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class pd2 implements ed, od7, mg7 {
    public final byte a;
    public final yd2 b;

    public pd2(yd2 yd2Var, byte b) {
        this.a = b;
        this.b = yd2Var;
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        byte b = this.a;
        yd2 yd2Var = this.b;
        switch (b) {
            case 2:
                yd2Var.o0(false);
                return true;
            case 3:
                yd2Var.o0(false);
                return true;
            default:
                return yd2Var.l0(tL_error);
        }
    }

    @Override
    public final void run(long j) {
        this.b.k0(j);
    }

    @Override
    public final void w(hd hdVar, int i) {
        TLRPC.TL_chatAdminRights c0;
        byte b = this.a;
        yd2 yd2Var = this.b;
        switch (b) {
            case 0:
                yd2Var.m0(true);
                return;
            case 1:
                yd2 yd2Var2 = this.b;
                yd2Var2.o0(true);
                rd2 rd2Var = new rd2(yd2Var2, (byte) 0);
                if (!yd2Var2.L && !yd2Var2.M) {
                    yd2Var2.getMessagesController().k(yd2Var2.x.id, yd2Var2.w, yd2Var2.Z0, yd2Var2, true, rd2Var, new pd2(yd2Var2, (byte) 3));
                    return;
                }
                ce7 messagesController = yd2Var2.getMessagesController();
                long j = yd2Var2.x.id;
                TLRPC.User user = yd2Var2.w;
                if (yd2Var2.L) {
                    c0 = yd2Var2.N;
                } else {
                    c0 = yd2.c0(false);
                }
                messagesController.d5(j, user, c0, yd2Var2.T, false, yd2Var2, yd2Var2.a1, yd2Var2.L, yd2Var2.Z0, rd2Var, new pd2(yd2Var2, (byte) 2));
                return;
            case 2:
            case 3:
            default:
                yd2Var.getClass();
                yd2Var.presentFragment(new gac(6, null));
                return;
            case 4:
                yd2Var.finishFragment();
                return;
            case 5:
                yd2Var.getClass();
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                w72 w72Var = new w72(yd2Var, twoStepVerificationActivity, (byte) 5);
                twoStepVerificationActivity.a0 = (byte) 0;
                twoStepVerificationActivity.c0 = w72Var;
                yd2Var.presentFragment(twoStepVerificationActivity);
                return;
        }
    }
}
