package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class df2 implements re, yj7, wm7 {
    public final byte a;
    public final mf2 b;

    public df2(mf2 mf2Var, byte b) {
        this.a = b;
        this.b = mf2Var;
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        byte b = this.a;
        mf2 mf2Var = this.b;
        switch (b) {
            case 2:
                mf2Var.y0(false);
                return true;
            case 3:
                mf2Var.y0(false);
                return true;
            default:
                return mf2Var.v0(tL_error);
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
        mf2 mf2Var = this.b;
        switch (b) {
            case 0:
                mf2Var.w0(true);
                return;
            case 1:
                mf2 mf2Var2 = this.b;
                mf2Var2.y0(true);
                ff2 ff2Var = new ff2(mf2Var2, (byte) 0);
                if (!mf2Var2.O && !mf2Var2.P) {
                    mf2Var2.getMessagesController().k(mf2Var2.x.id, mf2Var2.w, mf2Var2.c1, mf2Var2, true, ff2Var, new df2(mf2Var2, (byte) 3));
                    return;
                }
                mk7 messagesController = mf2Var2.getMessagesController();
                long j = mf2Var2.x.id;
                k2d k2dVar = mf2Var2.w;
                if (mf2Var2.O) {
                    m0 = mf2Var2.Q;
                } else {
                    m0 = mf2.m0(false);
                }
                messagesController.i5(j, k2dVar, m0, mf2Var2.W, false, mf2Var2, mf2Var2.d1, mf2Var2.O, mf2Var2.c1, ff2Var, new df2(mf2Var2, (byte) 2));
                return;
            case 2:
            case 3:
            default:
                mf2Var.getClass();
                mf2Var.presentFragment(new i6f(6, null));
                return;
            case 4:
                mf2Var.finishFragment();
                return;
            case 5:
                mf2Var.getClass();
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                f92 f92Var = new f92(mf2Var, twoStepVerificationActivity, (byte) 5);
                twoStepVerificationActivity.c0 = (byte) 0;
                twoStepVerificationActivity.e0 = f92Var;
                mf2Var.presentFragment(twoStepVerificationActivity);
                return;
        }
    }
}
