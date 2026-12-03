package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class sa5 implements Runnable {
    public final fd5 a;

    public sa5(fd5 fd5Var) {
        this.a = fd5Var;
    }

    @Override
    public final void run() {
        int i;
        fd5 fd5Var = this.a;
        ura uraVar = fd5Var.J1;
        mc5 mc5Var = fd5Var.K1;
        if (mc5Var != null && !fd5Var.I) {
            me2 me2Var = fd5Var.P2;
            if (me2Var != null) {
                i = me2Var.b.schedule_date;
            } else {
                i = fd5Var.Y3;
            }
            if (i != 0) {
                int currentTime = i - ConnectionsManager.getInstance(fd5Var.j1.a).getCurrentTime();
                if (currentTime >= 86400) {
                    mc5Var.l(qf6.G(Math.round(currentTime / 86400.0f), "Days", new Object[0]), false);
                } else {
                    mc5Var.l(pl.k0(Math.abs(currentTime)), false);
                    if (currentTime < 0 && uraVar.getTag() == null) {
                        uraVar.setTag(1);
                        uraVar.l(qf6.M0(2131743076, null), false);
                    }
                }
                fd5Var.L1.l(qf6.W(3, i, true), false);
                pl.f3(fd5Var.k4, 1000L);
            }
        }
    }
}
