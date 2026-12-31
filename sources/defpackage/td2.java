package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class td2 implements te, sf7, qi7 {
    public final byte a;
    public final ce2 b;

    public td2(ce2 ce2Var, byte b) {
        this.a = b;
        this.b = ce2Var;
    }

    @Override
    public final boolean i(jxb jxbVar) {
        byte b = this.a;
        ce2 ce2Var = this.b;
        switch (b) {
            case 2:
                ce2Var.x0(false);
                return true;
            case 3:
                ce2Var.x0(false);
                return true;
            default:
                return ce2Var.u0(jxbVar);
        }
    }

    @Override
    public final void q(bf bfVar, int i) {
        jqb l0;
        byte b = this.a;
        ce2 ce2Var = this.b;
        switch (b) {
            case 0:
                ce2Var.v0(true);
                return;
            case 1:
                ce2 ce2Var2 = this.b;
                ce2Var2.x0(true);
                vd2 vd2Var = new vd2(ce2Var2, (byte) 0);
                if (!ce2Var2.O && !ce2Var2.P) {
                    ce2Var2.getMessagesController().k(ce2Var2.x.id, ce2Var2.w, ce2Var2.c1, ce2Var2, true, vd2Var, new td2(ce2Var2, (byte) 3));
                    return;
                }
                gg7 messagesController = ce2Var2.getMessagesController();
                long j = ce2Var2.x.id;
                s8d s8dVar = ce2Var2.w;
                if (ce2Var2.O) {
                    l0 = ce2Var2.Q;
                } else {
                    l0 = ce2.l0(false);
                }
                messagesController.i5(j, s8dVar, l0, ce2Var2.W, false, ce2Var2, ce2Var2.d1, ce2Var2.O, ce2Var2.c1, vd2Var, new td2(ce2Var2, (byte) 2));
                return;
            case 2:
            case 3:
            default:
                ce2Var.getClass();
                ce2Var.presentFragment(new nef(6, null));
                return;
            case 4:
                ce2Var.finishFragment();
                return;
            case 5:
                ce2Var.getClass();
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                y72 y72Var = new y72(ce2Var, twoStepVerificationActivity, (byte) 5);
                twoStepVerificationActivity.c0 = (byte) 0;
                twoStepVerificationActivity.e0 = y72Var;
                ce2Var.presentFragment(twoStepVerificationActivity);
                return;
        }
    }

    @Override
    public final void run(long j) {
        this.b.t0(j);
    }
}
