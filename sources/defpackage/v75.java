package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class v75 implements Runnable {
    public final ha5 a;

    public v75(ha5 ha5Var) {
        this.a = ha5Var;
    }

    @Override
    public final void run() {
        int i;
        ha5 ha5Var = this.a;
        qoa qoaVar = ha5Var.N1;
        p95 p95Var = ha5Var.O1;
        if (p95Var != null && !ha5Var.J) {
            dd2 dd2Var = ha5Var.T2;
            if (dd2Var != null) {
                i = dd2Var.b.schedule_date;
            } else {
                i = ha5Var.c4;
            }
            if (i != 0) {
                int currentTime = i - ConnectionsManager.getInstance(ha5Var.n1.a).getCurrentTime();
                if (currentTime >= 86400) {
                    p95Var.l(sc6.G(Math.round(currentTime / 86400.0f), "Days", new Object[0]), false);
                } else {
                    p95Var.l(gl.k0(Math.abs(currentTime)), false);
                    if (currentTime < 0 && qoaVar.getTag() == null) {
                        qoaVar.setTag(1);
                        qoaVar.l(sc6.M0(2131743085, null), false);
                    }
                }
                ha5Var.P1.l(sc6.W(3, i, true), false);
                gl.e3(ha5Var.o4, 1000L);
            }
        }
    }
}
