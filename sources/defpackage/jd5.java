package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class jd5 implements Runnable {
    public final vf5 a;

    public jd5(vf5 vf5Var) {
        this.a = vf5Var;
    }

    @Override
    public final void run() {
        int i;
        vf5 vf5Var = this.a;
        wva wvaVar = vf5Var.J1;
        df5 df5Var = vf5Var.K1;
        if (df5Var != null && !vf5Var.I) {
            ze2 ze2Var = vf5Var.P2;
            if (ze2Var != null) {
                i = ze2Var.b.schedule_date;
            } else {
                i = vf5Var.Y3;
            }
            if (i != 0) {
                int currentTime = i - ConnectionsManager.getInstance(vf5Var.j1.a).getCurrentTime();
                if (currentTime >= 86400) {
                    df5Var.l(ii6.G(Math.round(currentTime / 86400.0f), "Days", new Object[0]), false);
                } else {
                    df5Var.l(bm.k0(Math.abs(currentTime)), false);
                    if (currentTime < 0 && wvaVar.getTag() == null) {
                        wvaVar.setTag(1);
                        wvaVar.l(ii6.M0(2131742995, null), false);
                    }
                }
                vf5Var.L1.l(ii6.W(3, i, true), false);
                bm.g3(vf5Var.k4, 1000L);
            }
        }
    }
}
