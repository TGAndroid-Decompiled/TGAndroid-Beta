package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class lc5 implements Runnable {
    public final xe5 a;

    public lc5(xe5 xe5Var) {
        this.a = xe5Var;
    }

    @Override
    public final void run() {
        int i;
        xe5 xe5Var = this.a;
        qua quaVar = xe5Var.J1;
        fe5 fe5Var = xe5Var.K1;
        if (fe5Var != null && !xe5Var.I) {
            ue2 ue2Var = xe5Var.P2;
            if (ue2Var != null) {
                i = ue2Var.b.schedule_date;
            } else {
                i = xe5Var.Y3;
            }
            if (i != 0) {
                int currentTime = i - ConnectionsManager.getInstance(xe5Var.j1.a).getCurrentTime();
                if (currentTime >= 86400) {
                    fe5Var.l(kh6.G(Math.round(currentTime / 86400.0f), "Days", new Object[0]), false);
                } else {
                    fe5Var.l(bm.k0(Math.abs(currentTime)), false);
                    if (currentTime < 0 && quaVar.getTag() == null) {
                        quaVar.setTag(1);
                        quaVar.l(kh6.M0(2131743026, null), false);
                    }
                }
                xe5Var.L1.l(kh6.W(3, i, true), false);
                bm.g3(xe5Var.k4, 1000L);
            }
        }
    }
}
