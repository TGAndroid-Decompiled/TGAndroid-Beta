package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class ra5 implements Runnable {
    public final ed5 a;

    public ra5(ed5 ed5Var) {
        this.a = ed5Var;
    }

    @Override
    public final void run() {
        int i;
        ed5 ed5Var = this.a;
        ura uraVar = ed5Var.J1;
        lc5 lc5Var = ed5Var.K1;
        if (lc5Var != null && !ed5Var.I) {
            le2 le2Var = ed5Var.P2;
            if (le2Var != null) {
                i = le2Var.b.schedule_date;
            } else {
                i = ed5Var.Y3;
            }
            if (i != 0) {
                int currentTime = i - ConnectionsManager.getInstance(ed5Var.j1.a).getCurrentTime();
                if (currentTime >= 86400) {
                    lc5Var.l(pf6.G(Math.round(currentTime / 86400.0f), "Days", new Object[0]), false);
                } else {
                    lc5Var.l(ol.k0(Math.abs(currentTime)), false);
                    if (currentTime < 0 && uraVar.getTag() == null) {
                        uraVar.setTag(1);
                        uraVar.l(pf6.M0(2131743079, null), false);
                    }
                }
                ed5Var.L1.l(pf6.W(3, i, true), false);
                ol.e3(ed5Var.k4, 1000L);
            }
        }
    }
}
