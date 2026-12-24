package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class lj5 implements Runnable {
    public final yl5 a;

    public lj5(yl5 yl5Var) {
        this.a = yl5Var;
    }

    @Override
    public final void run() {
        int i;
        yl5 yl5Var = this.a;
        p5b p5bVar = yl5Var.M1;
        gl5 gl5Var = yl5Var.N1;
        if (gl5Var != null && !yl5Var.L) {
            fh2 fh2Var = yl5Var.S2;
            if (fh2Var != null) {
                i = fh2Var.b.schedule_date;
            } else {
                i = yl5Var.b4;
            }
            if (i != 0) {
                int currentTime = i - ConnectionsManager.getInstance(yl5Var.m1.a).getCurrentTime();
                if (currentTime >= 86400) {
                    gl5Var.l(xo6.G(Math.round(currentTime / 86400.0f), "Days", new Object[0]), false);
                } else {
                    gl5Var.l(cn.k0(Math.abs(currentTime)), false);
                    if (currentTime < 0 && p5bVar.getTag() == null) {
                        p5bVar.setTag(1);
                        p5bVar.l(xo6.M0(2131742883, null), false);
                    }
                }
                yl5Var.O1.l(xo6.W(3, i, true), false);
                cn.h3(yl5Var.n4, 1000L);
            }
        }
    }
}
