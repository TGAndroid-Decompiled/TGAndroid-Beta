package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class ab5 implements Runnable {
    public final nd5 a;

    public ab5(nd5 nd5Var) {
        this.a = nd5Var;
    }

    @Override
    public final void run() {
        int i;
        nd5 nd5Var = this.a;
        gta gtaVar = nd5Var.J1;
        uc5 uc5Var = nd5Var.K1;
        if (uc5Var != null && !nd5Var.I) {
            le2 le2Var = nd5Var.P2;
            if (le2Var != null) {
                i = le2Var.b.schedule_date;
            } else {
                i = nd5Var.Y3;
            }
            if (i != 0) {
                int currentTime = i - ConnectionsManager.getInstance(nd5Var.j1.a).getCurrentTime();
                if (currentTime >= 86400) {
                    uc5Var.l(ag6.G(Math.round(currentTime / 86400.0f), "Days", new Object[0]), false);
                } else {
                    uc5Var.l(pl.k0(Math.abs(currentTime)), false);
                    if (currentTime < 0 && gtaVar.getTag() == null) {
                        gtaVar.setTag(1);
                        gtaVar.l(ag6.M0(2131743034, null), false);
                    }
                }
                nd5Var.L1.l(ag6.W(3, i, true), false);
                pl.f3(nd5Var.k4, 1000L);
            }
        }
    }
}
