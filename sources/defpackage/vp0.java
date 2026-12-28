package defpackage;

import org.telegram.ui.ProfileActivity;
public final class vp0 implements Runnable {
    public final byte a;
    public final yv1 b;
    public final long c;

    public vp0(long j, yv1 yv1Var) {
        this.a = (byte) 7;
        this.c = j;
        this.b = yv1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yv1 yv1Var = this.b;
        long j = this.c;
        switch (b) {
            case 0:
                u41.b0(yv1Var).I(2131624238, ki6.M0(2131744545, null), nm.X2(ki6.H(',', "StarsGiveawaySentPopupInfo", (int) j))).k(true);
                return;
            case 1:
                yv1Var.getMessagesController().j3(0, j, true);
                return;
            case 2:
                yv1Var.j6.put(j, 0);
                nwe nweVar = yv1Var.k2;
                if (nweVar != null) {
                    nweVar.setAllTopicsHidden(false);
                }
                if (j == yv1Var.w4) {
                    yv1Var.H0.J(false);
                    return;
                }
                return;
            case 3:
                yv1 yv1Var2 = this.b;
                n41 v = u41.v(yv1Var2.getParentActivity(), yv1Var2, null, 1, this.c, 1, yv1Var2.getThemedColor(aje.oj), yv1Var2.getThemedColor(aje.qj), 5000, true, null);
                v.k = true;
                v.k(true);
                return;
            case 4:
                yv1Var.presentFragment(yv1.ra(j));
                return;
            case 5:
                yv1Var.presentFragment(ProfileActivity.m3(j));
                return;
            case 6:
                yv1Var.r9(j);
                return;
            default:
                yv1Var.presentFragment(new ProfileActivity(ss6.k(j, "user_id"), null));
                return;
        }
    }

    public vp0(yv1 yv1Var, long j, byte b) {
        this.a = b;
        this.b = yv1Var;
        this.c = j;
    }
}
