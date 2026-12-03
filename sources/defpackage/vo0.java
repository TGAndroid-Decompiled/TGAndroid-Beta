package defpackage;

import org.telegram.ui.ProfileActivity;
public final class vo0 implements Runnable {
    public final byte a;
    public final cw1 b;
    public final long c;

    public vo0(long j, cw1 cw1Var) {
        this.a = (byte) 7;
        this.c = j;
        this.b = cw1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cw1 cw1Var = this.b;
        long j = this.c;
        switch (b) {
            case 0:
                c41.b0(cw1Var).I(2131624223, qf6.M0(2131744732, null), pl.U2(qf6.H(',', "StarsGiveawaySentPopupInfo", (int) j))).k(true);
                return;
            case 1:
                cw1Var.getMessagesController().e3(0, j, true);
                return;
            case 2:
                cw1Var.e6.put(j, 0);
                j7c j7cVar = cw1Var.g2;
                if (j7cVar != null) {
                    j7cVar.setAllTopicsHidden(false);
                }
                if (j == cw1Var.s4) {
                    cw1Var.D0.J(false);
                    return;
                }
                return;
            case 3:
                cw1Var.presentFragment(cw1.ga(j));
                return;
            case 4:
                cw1Var.presentFragment(ProfileActivity.Q2(j));
                return;
            case 5:
                cw1 cw1Var2 = this.b;
                u31 v = c41.v(cw1Var2.getParentActivity(), cw1Var2, null, 1, this.c, 1, cw1Var2.getThemedColor(wtb.wj), cw1Var2.getThemedColor(wtb.yj), 5000, true, null);
                v.k = true;
                v.k(true);
                return;
            case 6:
                cw1Var.g9(j);
                return;
            default:
                cw1Var.presentFragment(new ProfileActivity(x07.k(j, "user_id"), null));
                return;
        }
    }

    public vo0(cw1 cw1Var, long j, byte b) {
        this.a = b;
        this.b = cw1Var;
        this.c = j;
    }
}
