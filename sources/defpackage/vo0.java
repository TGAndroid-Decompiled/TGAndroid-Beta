package defpackage;

import org.telegram.ui.ProfileActivity;
public final class vo0 implements Runnable {
    public final byte a;
    public final bw1 b;
    public final long c;

    public vo0(long j, bw1 bw1Var) {
        this.a = (byte) 7;
        this.c = j;
        this.b = bw1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bw1 bw1Var = this.b;
        long j = this.c;
        switch (b) {
            case 0:
                c41.b0(bw1Var).I(2131624223, ag6.M0(2131744690, null), pl.U2(ag6.H(',', "StarsGiveawaySentPopupInfo", (int) j))).k(true);
                return;
            case 1:
                bw1Var.getMessagesController().e3(0, j, true);
                return;
            case 2:
                bw1Var.e6.put(j, 0);
                x8c x8cVar = bw1Var.g2;
                if (x8cVar != null) {
                    x8cVar.setAllTopicsHidden(false);
                }
                if (j == bw1Var.s4) {
                    bw1Var.D0.J(false);
                    return;
                }
                return;
            case 3:
                bw1 bw1Var2 = this.b;
                u31 v = c41.v(bw1Var2.getParentActivity(), bw1Var2, null, 1, this.c, 1, bw1Var2.getThemedColor(lvb.wj), bw1Var2.getThemedColor(lvb.yj), 5000, true, null);
                v.k = true;
                v.k(true);
                return;
            case 4:
                bw1Var.presentFragment(bw1.ga(j));
                return;
            case 5:
                bw1Var.presentFragment(ProfileActivity.Q2(j));
                return;
            case 6:
                bw1Var.g9(j);
                return;
            default:
                bw1Var.presentFragment(new ProfileActivity(wx6.k(j, "user_id"), null));
                return;
        }
    }

    public vo0(bw1 bw1Var, long j, byte b) {
        this.a = b;
        this.b = bw1Var;
        this.c = j;
    }
}
