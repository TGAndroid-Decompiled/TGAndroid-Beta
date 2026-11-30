package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class qd2 implements fd, qe7, ph7 {
    public final byte a;
    public final zd2 b;

    public qd2(zd2 zd2Var, byte b) {
        this.a = b;
        this.b = zd2Var;
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        byte b = this.a;
        zd2 zd2Var = this.b;
        switch (b) {
            case 2:
                zd2Var.p0(false);
                return true;
            case 3:
                zd2Var.p0(false);
                return true;
            default:
                return zd2Var.m0(tL_error);
        }
    }

    @Override
    public final void run(long j) {
        this.b.l0(j);
    }

    @Override
    public final void u(id idVar, int i) {
        TLRPC.TL_chatAdminRights d0;
        byte b = this.a;
        zd2 zd2Var = this.b;
        switch (b) {
            case 0:
                zd2Var.n0(true);
                return;
            case 1:
                zd2 zd2Var2 = this.b;
                zd2Var2.p0(true);
                sd2 sd2Var = new sd2(zd2Var2, (byte) 0);
                if (!zd2Var2.L && !zd2Var2.M) {
                    zd2Var2.getMessagesController().k(zd2Var2.x.id, zd2Var2.w, zd2Var2.Z0, zd2Var2, true, sd2Var, new qd2(zd2Var2, (byte) 3));
                    return;
                }
                ef7 messagesController = zd2Var2.getMessagesController();
                long j = zd2Var2.x.id;
                TLRPC.User user = zd2Var2.w;
                if (zd2Var2.L) {
                    d0 = zd2Var2.N;
                } else {
                    d0 = zd2.d0(false);
                }
                messagesController.d5(j, user, d0, zd2Var2.T, false, zd2Var2, zd2Var2.a1, zd2Var2.L, zd2Var2.Z0, sd2Var, new qd2(zd2Var2, (byte) 2));
                return;
            case 2:
            case 3:
            default:
                zd2Var.getClass();
                zd2Var.presentFragment(new nbc(6, null));
                return;
            case 4:
                zd2Var.finishFragment();
                return;
            case 5:
                zd2Var.getClass();
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                x72 x72Var = new x72(zd2Var, twoStepVerificationActivity, (byte) 5);
                twoStepVerificationActivity.a0 = (byte) 0;
                twoStepVerificationActivity.c0 = x72Var;
                zd2Var.presentFragment(twoStepVerificationActivity);
                return;
        }
    }
}
