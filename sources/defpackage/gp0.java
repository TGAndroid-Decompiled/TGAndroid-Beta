package defpackage;

import org.telegram.ui.ProfileActivity;
public final class gp0 implements Runnable {
    public final byte a;
    public final gw1 b;
    public final long c;

    public gp0(long j, gw1 gw1Var) {
        this.a = (byte) 7;
        this.c = j;
        this.b = gw1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gw1 gw1Var = this.b;
        long j = this.c;
        switch (b) {
            case 0:
                m41.b0(gw1Var).I(2131624224, fi6.M0(2131744652, null), bm.V2(fi6.H(',', "StarsGiveawaySentPopupInfo", (int) j))).k(true);
                return;
            case 1:
                gw1Var.getMessagesController().e3(0, j, true);
                return;
            case 2:
                gw1Var.e6.put(j, 0);
                kbc kbcVar = gw1Var.g2;
                if (kbcVar != null) {
                    kbcVar.setAllTopicsHidden(false);
                }
                if (j == gw1Var.s4) {
                    gw1Var.D0.J(false);
                    return;
                }
                return;
            case 3:
                gw1 gw1Var2 = this.b;
                e41 v = m41.v(gw1Var2.getParentActivity(), gw1Var2, null, 1, this.c, 1, gw1Var2.getThemedColor(vxb.oj), gw1Var2.getThemedColor(vxb.qj), 5000, true, null);
                v.k = true;
                v.k(true);
                return;
            case 4:
                gw1Var.presentFragment(gw1.da(j));
                return;
            case 5:
                gw1Var.presentFragment(ProfileActivity.b3(j));
                return;
            case 6:
                gw1Var.d9(j);
                return;
            default:
                gw1Var.presentFragment(new ProfileActivity(a37.k(j, "user_id"), null));
                return;
        }
    }

    public gp0(gw1 gw1Var, long j, byte b) {
        this.a = b;
        this.b = gw1Var;
        this.c = j;
    }
}
