package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class gb5 implements Runnable {
    public final td5 a;

    public gb5(td5 td5Var) {
        this.a = td5Var;
    }

    @Override
    public final void run() {
        int i;
        td5 td5Var = this.a;
        tta ttaVar = td5Var.J1;
        ad5 ad5Var = td5Var.K1;
        if (ad5Var != null && !td5Var.I) {
            qe2 qe2Var = td5Var.P2;
            if (qe2Var != null) {
                i = qe2Var.b.schedule_date;
            } else {
                i = td5Var.Y3;
            }
            if (i != 0) {
                int currentTime = i - ConnectionsManager.getInstance(td5Var.j1.a).getCurrentTime();
                if (currentTime >= 86400) {
                    ad5Var.l(fg6.G(Math.round(currentTime / 86400.0f), "Days", new Object[0]), false);
                } else {
                    ad5Var.l(ul.k0(Math.abs(currentTime)), false);
                    if (currentTime < 0 && ttaVar.getTag() == null) {
                        ttaVar.setTag(1);
                        ttaVar.l(fg6.M0(2131743035, null), false);
                    }
                }
                td5Var.L1.l(fg6.W(3, i, true), false);
                ul.f3(td5Var.k4, 1000L);
            }
        }
    }
}
