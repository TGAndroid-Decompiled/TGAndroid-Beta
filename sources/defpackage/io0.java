package defpackage;

import org.telegram.ui.ProfileActivity;
public final class io0 implements Runnable {
    public final byte a;
    public final ov1 b;
    public final long c;

    public io0(long j, ov1 ov1Var) {
        this.a = (byte) 7;
        this.c = j;
        this.b = ov1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ov1 ov1Var = this.b;
        long j = this.c;
        switch (b) {
            case 0:
                p31.b0(ov1Var).I(2131624223, ve6.M0(2131744741, null), gl.T2(ve6.H(',', "StarsGiveawaySentPopupInfo", (int) j))).k(true);
                return;
            case 1:
                ov1Var.getMessagesController().e3(0, j, true);
                return;
            case 2:
                ov1Var.e6.put(j, 0);
                o6c o6cVar = ov1Var.g2;
                if (o6cVar != null) {
                    o6cVar.setAllTopicsHidden(false);
                }
                if (j == ov1Var.s4) {
                    ov1Var.D0.J(false);
                    return;
                }
                return;
            case 3:
                ov1 ov1Var2 = this.b;
                h31 v = p31.v(ov1Var2.getParentActivity(), ov1Var2, null, 1, this.c, 1, ov1Var2.getThemedColor(ctb.wj), ov1Var2.getThemedColor(ctb.yj), 5000, true, null);
                v.k = true;
                v.k(true);
                return;
            case 4:
                ov1Var.presentFragment(ov1.fa(j));
                return;
            case 5:
                ov1Var.presentFragment(ProfileActivity.P2(j));
                return;
            case 6:
                ov1Var.f9(j);
                return;
            default:
                ov1Var.presentFragment(new ProfileActivity(sw6.k(j, "user_id"), null));
                return;
        }
    }

    public io0(ov1 ov1Var, long j, byte b) {
        this.a = b;
        this.b = ov1Var;
        this.c = j;
    }
}
