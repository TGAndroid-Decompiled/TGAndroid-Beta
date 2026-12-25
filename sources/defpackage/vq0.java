package defpackage;

import org.telegram.ui.ProfileActivity;
public final class vq0 implements Runnable {
    public final byte a;
    public final wx1 b;
    public final long c;

    public vq0(long j, wx1 wx1Var) {
        this.a = (byte) 7;
        this.c = j;
        this.b = wx1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wx1 wx1Var = this.b;
        long j = this.c;
        switch (b) {
            case 0:
                b61.b0(wx1Var).I(2131624238, uo6.M0(2131744545, null), cn.W2(uo6.H(',', "StarsGiveawaySentPopupInfo", (int) j))).k(true);
                return;
            case 1:
                wx1Var.getMessagesController().j3(0, j, true);
                return;
            case 2:
                wx1Var.i6.put(j, 0);
                ykc ykcVar = wx1Var.k2;
                if (ykcVar != null) {
                    ykcVar.setAllTopicsHidden(false);
                }
                if (j == wx1Var.w4) {
                    wx1Var.H0.J(false);
                    return;
                }
                return;
            case 3:
                wx1 wx1Var2 = this.b;
                u51 v = b61.v(wx1Var2.getParentActivity(), wx1Var2, null, 1, this.c, 1, wx1Var2.getThemedColor(d7c.oj), wx1Var2.getThemedColor(d7c.qj), 5000, true, null);
                v.k = true;
                v.k(true);
                return;
            case 4:
                wx1Var.presentFragment(wx1.oa(j));
                return;
            case 5:
                wx1Var.presentFragment(ProfileActivity.m3(j));
                return;
            case 6:
                wx1Var.o9(j);
                return;
            default:
                wx1Var.presentFragment(new ProfileActivity(jz6.j(j, "user_id"), null));
                return;
        }
    }

    public vq0(wx1 wx1Var, long j, byte b) {
        this.a = b;
        this.b = wx1Var;
        this.c = j;
    }
}
