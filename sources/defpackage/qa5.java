package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class qa5 implements Runnable {
    public final dd5 a;

    public qa5(dd5 dd5Var) {
        this.a = dd5Var;
    }

    @Override
    public final void run() {
        int i;
        dd5 dd5Var = this.a;
        tra traVar = dd5Var.J1;
        kc5 kc5Var = dd5Var.K1;
        if (kc5Var != null && !dd5Var.I) {
            le2 le2Var = dd5Var.P2;
            if (le2Var != null) {
                i = le2Var.b.schedule_date;
            } else {
                i = dd5Var.Y3;
            }
            if (i != 0) {
                int currentTime = i - ConnectionsManager.getInstance(dd5Var.j1.a).getCurrentTime();
                if (currentTime >= 86400) {
                    kc5Var.l(of6.G(Math.round(currentTime / 86400.0f), "Days", new Object[0]), false);
                } else {
                    kc5Var.l(ol.k0(Math.abs(currentTime)), false);
                    if (currentTime < 0 && traVar.getTag() == null) {
                        traVar.setTag(1);
                        traVar.l(of6.M0(2131743079, null), false);
                    }
                }
                dd5Var.L1.l(of6.W(3, i, true), false);
                ol.e3(dd5Var.k4, 1000L);
            }
        }
    }
}
