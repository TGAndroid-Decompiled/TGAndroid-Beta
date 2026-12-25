package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class sh2 implements we, op7, ks7 {
    public final byte a;
    public final bi2 b;

    public sh2(bi2 bi2Var, byte b) {
        this.a = b;
        this.b = bi2Var;
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        byte b = this.a;
        bi2 bi2Var = this.b;
        switch (b) {
            case 2:
                bi2Var.y0(false);
                return true;
            case 3:
                bi2Var.y0(false);
                return true;
            default:
                return bi2Var.v0(tL_error);
        }
    }

    @Override
    public final void run(long j) {
        this.b.t0(j);
    }

    @Override
    public final void y(ef efVar, int i) {
        TLRPC.TL_chatAdminRights l0;
        byte b = this.a;
        bi2 bi2Var = this.b;
        switch (b) {
            case 0:
                bi2Var.w0(true);
                return;
            case 1:
                bi2 bi2Var2 = this.b;
                bi2Var2.y0(true);
                uh2 uh2Var = new uh2(bi2Var2, (byte) 0);
                if (!bi2Var2.O && !bi2Var2.P) {
                    bi2Var2.getMessagesController().k(bi2Var2.x.id, bi2Var2.w, bi2Var2.c1, bi2Var2, true, uh2Var, new sh2(bi2Var2, (byte) 3));
                    return;
                }
                cq7 messagesController = bi2Var2.getMessagesController();
                long j = bi2Var2.x.id;
                TLRPC.User user = bi2Var2.w;
                if (bi2Var2.O) {
                    l0 = bi2Var2.Q;
                } else {
                    l0 = bi2.l0(false);
                }
                messagesController.j5(j, user, l0, bi2Var2.W, false, bi2Var2, bi2Var2.d1, bi2Var2.O, bi2Var2.c1, uh2Var, new sh2(bi2Var2, (byte) 2));
                return;
            case 2:
            case 3:
            default:
                bi2Var.getClass();
                bi2Var.presentFragment(new lrc(6, null));
                return;
            case 4:
                bi2Var.finishFragment();
                return;
            case 5:
                bi2Var.getClass();
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                jb2 jb2Var = new jb2(bi2Var, twoStepVerificationActivity, (byte) 5);
                twoStepVerificationActivity.c0 = (byte) 0;
                twoStepVerificationActivity.e0 = jb2Var;
                bi2Var.presentFragment(twoStepVerificationActivity);
                return;
        }
    }
}
