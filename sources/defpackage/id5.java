package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class id5 implements Runnable {
    public final uf5 a;

    public id5(uf5 uf5Var) {
        this.a = uf5Var;
    }

    @Override
    public final void run() {
        int i;
        uf5 uf5Var = this.a;
        vva vvaVar = uf5Var.J1;
        cf5 cf5Var = uf5Var.K1;
        if (cf5Var != null && !uf5Var.I) {
            ze2 ze2Var = uf5Var.P2;
            if (ze2Var != null) {
                i = ze2Var.b.schedule_date;
            } else {
                i = uf5Var.Y3;
            }
            if (i != 0) {
                int currentTime = i - ConnectionsManager.getInstance(uf5Var.j1.a).getCurrentTime();
                if (currentTime >= 86400) {
                    cf5Var.l(hi6.G(Math.round(currentTime / 86400.0f), "Days", new Object[0]), false);
                } else {
                    cf5Var.l(bm.k0(Math.abs(currentTime)), false);
                    if (currentTime < 0 && vvaVar.getTag() == null) {
                        vvaVar.setTag(1);
                        vvaVar.l(hi6.M0(2131742995, null), false);
                    }
                }
                uf5Var.L1.l(hi6.W(3, i, true), false);
                bm.g3(uf5Var.k4, 1000L);
            }
        }
    }
}
