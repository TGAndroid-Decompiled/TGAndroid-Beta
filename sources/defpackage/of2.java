package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class of2 implements vd, ti7, ql7 {
    public final byte a;
    public final xf2 b;

    public of2(xf2 xf2Var, byte b) {
        this.a = b;
        this.b = xf2Var;
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        byte b = this.a;
        xf2 xf2Var = this.b;
        switch (b) {
            case 2:
                xf2Var.r0(false);
                return true;
            case 3:
                xf2Var.r0(false);
                return true;
            default:
                return xf2Var.o0(tL_error);
        }
    }

    @Override
    public final void o(de deVar, int i) {
        TLRPC.TL_chatAdminRights f0;
        byte b = this.a;
        xf2 xf2Var = this.b;
        switch (b) {
            case 0:
                xf2Var.p0(true);
                return;
            case 1:
                xf2 xf2Var2 = this.b;
                xf2Var2.r0(true);
                qf2 qf2Var = new qf2(xf2Var2, (byte) 0);
                if (!xf2Var2.L && !xf2Var2.M) {
                    xf2Var2.getMessagesController().k(xf2Var2.x.id, xf2Var2.w, xf2Var2.Z0, xf2Var2, true, qf2Var, new of2(xf2Var2, (byte) 3));
                    return;
                }
                ij7 messagesController = xf2Var2.getMessagesController();
                long j = xf2Var2.x.id;
                TLRPC.User user = xf2Var2.w;
                if (xf2Var2.L) {
                    f0 = xf2Var2.N;
                } else {
                    f0 = xf2.f0(false);
                }
                messagesController.e5(j, user, f0, xf2Var2.T, false, xf2Var2, xf2Var2.a1, xf2Var2.L, xf2Var2.Z0, qf2Var, new of2(xf2Var2, (byte) 2));
                return;
            case 2:
            case 3:
            default:
                xf2Var.getClass();
                xf2Var.presentFragment(new mhc(6, null));
                return;
            case 4:
                xf2Var.finishFragment();
                return;
            case 5:
                xf2Var.getClass();
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                l92 l92Var = new l92(xf2Var, twoStepVerificationActivity, (byte) 5);
                twoStepVerificationActivity.Z = (byte) 0;
                twoStepVerificationActivity.b0 = l92Var;
                xf2Var.presentFragment(twoStepVerificationActivity);
                return;
        }
    }

    @Override
    public final void run(long j) {
        this.b.n0(j);
    }
}
