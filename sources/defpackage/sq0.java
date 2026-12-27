package defpackage;

import org.telegram.ui.ProfileActivity;
public final class sq0 implements Runnable {
    public final byte a;
    public final rx1 b;
    public final long c;

    public sq0(long j, rx1 rx1Var) {
        this.a = (byte) 7;
        this.c = j;
        this.b = rx1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rx1 rx1Var = this.b;
        long j = this.c;
        switch (b) {
            case 0:
                x51.b0(rx1Var).I(2131624238, qo6.M0(2131744545, null), an.X2(qo6.H(',', "StarsGiveawaySentPopupInfo", (int) j))).k(true);
                return;
            case 1:
                rx1Var.getMessagesController().j3(0, j, true);
                return;
            case 2:
                rx1Var.j6.put(j, 0);
                m5e m5eVar = rx1Var.k2;
                if (m5eVar != null) {
                    m5eVar.setAllTopicsHidden(false);
                }
                if (j == rx1Var.w4) {
                    rx1Var.H0.J(false);
                    return;
                }
                return;
            case 3:
                rx1 rx1Var2 = this.b;
                q51 v = x51.v(rx1Var2.getParentActivity(), rx1Var2, null, 1, this.c, 1, rx1Var2.getThemedColor(ord.oj), rx1Var2.getThemedColor(ord.qj), 5000, true, null);
                v.k = true;
                v.k(true);
                return;
            case 4:
                rx1Var.presentFragment(rx1.ra(j));
                return;
            case 5:
                rx1Var.presentFragment(ProfileActivity.m3(j));
                return;
            case 6:
                rx1Var.r9(j);
                return;
            default:
                rx1Var.presentFragment(new ProfileActivity(qz6.j(j, "user_id"), null));
                return;
        }
    }

    public sq0(rx1 rx1Var, long j, byte b) {
        this.a = b;
        this.b = rx1Var;
        this.c = j;
    }
}
