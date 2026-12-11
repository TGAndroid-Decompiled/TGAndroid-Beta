package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class ff2 implements ud, wh7, tk7 {
    public final byte a;
    public final of2 b;

    public ff2(of2 of2Var, byte b) {
        this.a = b;
        this.b = of2Var;
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        byte b = this.a;
        of2 of2Var = this.b;
        switch (b) {
            case 2:
                of2Var.r0(false);
                return true;
            case 3:
                of2Var.r0(false);
                return true;
            default:
                return of2Var.o0(tL_error);
        }
    }

    @Override
    public final void p(ce ceVar, int i) {
        TLRPC.TL_chatAdminRights f0;
        byte b = this.a;
        of2 of2Var = this.b;
        switch (b) {
            case 0:
                of2Var.p0(true);
                return;
            case 1:
                of2 of2Var2 = this.b;
                of2Var2.r0(true);
                hf2 hf2Var = new hf2(of2Var2, (byte) 0);
                if (!of2Var2.L && !of2Var2.M) {
                    of2Var2.getMessagesController().k(of2Var2.x.id, of2Var2.w, of2Var2.Z0, of2Var2, true, hf2Var, new ff2(of2Var2, (byte) 3));
                    return;
                }
                li7 messagesController = of2Var2.getMessagesController();
                long j = of2Var2.x.id;
                TLRPC.User user = of2Var2.w;
                if (of2Var2.L) {
                    f0 = of2Var2.N;
                } else {
                    f0 = of2.f0(false);
                }
                messagesController.e5(j, user, f0, of2Var2.T, false, of2Var2, of2Var2.a1, of2Var2.L, of2Var2.Z0, hf2Var, new ff2(of2Var2, (byte) 2));
                return;
            case 2:
            case 3:
            default:
                of2Var.getClass();
                of2Var.presentFragment(new tfc(6, null));
                return;
            case 4:
                of2Var.finishFragment();
                return;
            case 5:
                of2Var.getClass();
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                l92 l92Var = new l92(of2Var, twoStepVerificationActivity, (byte) 5);
                twoStepVerificationActivity.Z = (byte) 0;
                twoStepVerificationActivity.b0 = l92Var;
                of2Var.presentFragment(twoStepVerificationActivity);
                return;
        }
    }

    @Override
    public final void run(long j) {
        this.b.n0(j);
    }
}
