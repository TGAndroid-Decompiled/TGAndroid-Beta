package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class gd5 implements Runnable {
    public final sf5 a;

    public gd5(sf5 sf5Var) {
        this.a = sf5Var;
    }

    @Override
    public final void run() {
        int i;
        sf5 sf5Var = this.a;
        sva svaVar = sf5Var.J1;
        af5 af5Var = sf5Var.K1;
        if (af5Var != null && !sf5Var.I) {
            ze2 ze2Var = sf5Var.P2;
            if (ze2Var != null) {
                i = ze2Var.b.schedule_date;
            } else {
                i = sf5Var.Y3;
            }
            if (i != 0) {
                int currentTime = i - ConnectionsManager.getInstance(sf5Var.j1.a).getCurrentTime();
                if (currentTime >= 86400) {
                    af5Var.l(fi6.G(Math.round(currentTime / 86400.0f), "Days", new Object[0]), false);
                } else {
                    af5Var.l(bm.k0(Math.abs(currentTime)), false);
                    if (currentTime < 0 && svaVar.getTag() == null) {
                        svaVar.setTag(1);
                        svaVar.l(fi6.M0(2131742995, null), false);
                    }
                }
                sf5Var.L1.l(fi6.W(3, i, true), false);
                bm.g3(sf5Var.k4, 1000L);
            }
        }
    }
}
