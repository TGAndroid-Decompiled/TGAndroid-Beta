package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class ld5 implements Runnable {
    public final xf5 a;

    public ld5(xf5 xf5Var) {
        this.a = xf5Var;
    }

    @Override
    public final void run() {
        int i;
        xf5 xf5Var = this.a;
        yva yvaVar = xf5Var.J1;
        ff5 ff5Var = xf5Var.K1;
        if (ff5Var != null && !xf5Var.I) {
            ze2 ze2Var = xf5Var.P2;
            if (ze2Var != null) {
                i = ze2Var.b.schedule_date;
            } else {
                i = xf5Var.Y3;
            }
            if (i != 0) {
                int currentTime = i - ConnectionsManager.getInstance(xf5Var.j1.a).getCurrentTime();
                if (currentTime >= 86400) {
                    ff5Var.l(ki6.G(Math.round(currentTime / 86400.0f), "Days", new Object[0]), false);
                } else {
                    ff5Var.l(bm.k0(Math.abs(currentTime)), false);
                    if (currentTime < 0 && yvaVar.getTag() == null) {
                        yvaVar.setTag(1);
                        yvaVar.l(ki6.M0(2131742995, null), false);
                    }
                }
                xf5Var.L1.l(ki6.W(3, i, true), false);
                bm.g3(xf5Var.k4, 1000L);
            }
        }
    }
}
