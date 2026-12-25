package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class hj5 implements Runnable {
    public final ul5 a;

    public hj5(ul5 ul5Var) {
        this.a = ul5Var;
    }

    @Override
    public final void run() {
        int i;
        ul5 ul5Var = this.a;
        q4b q4bVar = ul5Var.M1;
        cl5 cl5Var = ul5Var.N1;
        if (cl5Var != null && !ul5Var.L) {
            dh2 dh2Var = ul5Var.S2;
            if (dh2Var != null) {
                i = dh2Var.b.schedule_date;
            } else {
                i = ul5Var.b4;
            }
            if (i != 0) {
                int currentTime = i - ConnectionsManager.getInstance(ul5Var.m1.a).getCurrentTime();
                if (currentTime >= 86400) {
                    cl5Var.l(uo6.G(Math.round(currentTime / 86400.0f), "Days", new Object[0]), false);
                } else {
                    cl5Var.l(cn.k0(Math.abs(currentTime)), false);
                    if (currentTime < 0 && q4bVar.getTag() == null) {
                        q4bVar.setTag(1);
                        q4bVar.l(uo6.M0(2131742886, null), false);
                    }
                }
                ul5Var.O1.l(uo6.W(3, i, true), false);
                cn.h3(ul5Var.n4, 1000L);
            }
        }
    }
}
