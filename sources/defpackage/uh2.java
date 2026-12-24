package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class uh2 implements we, bq7, ys7 {
    public final byte a;
    public final di2 b;

    public uh2(di2 di2Var, byte b) {
        this.a = b;
        this.b = di2Var;
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        byte b = this.a;
        di2 di2Var = this.b;
        switch (b) {
            case 2:
                di2Var.y0(false);
                return true;
            case 3:
                di2Var.y0(false);
                return true;
            default:
                return di2Var.u0(tL_error);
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
        di2 di2Var = this.b;
        switch (b) {
            case 0:
                di2Var.w0(true);
                return;
            case 1:
                di2 di2Var2 = this.b;
                di2Var2.y0(true);
                wh2 wh2Var = new wh2(di2Var2, (byte) 0);
                if (!di2Var2.O && !di2Var2.P) {
                    di2Var2.getMessagesController().k(di2Var2.x.id, di2Var2.w, di2Var2.c1, di2Var2, true, wh2Var, new uh2(di2Var2, (byte) 3));
                    return;
                }
                pq7 messagesController = di2Var2.getMessagesController();
                long j = di2Var2.x.id;
                TLRPC.User user = di2Var2.w;
                if (di2Var2.O) {
                    l0 = di2Var2.Q;
                } else {
                    l0 = di2.l0(false);
                }
                messagesController.i5(j, user, l0, di2Var2.W, false, di2Var2, di2Var2.d1, di2Var2.O, di2Var2.c1, wh2Var, new uh2(di2Var2, (byte) 2));
                return;
            case 2:
            case 3:
            default:
                di2Var.getClass();
                di2Var.presentFragment(new usc(6, null));
                return;
            case 4:
                di2Var.finishFragment();
                return;
            case 5:
                di2Var.getClass();
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                lb2 lb2Var = new lb2(di2Var, twoStepVerificationActivity, (byte) 5);
                twoStepVerificationActivity.c0 = (byte) 0;
                twoStepVerificationActivity.e0 = lb2Var;
                di2Var.presentFragment(twoStepVerificationActivity);
                return;
        }
    }
}
