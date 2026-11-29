package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class q85 implements Runnable {
    public final db5 a;

    public q85(db5 db5Var) {
        this.a = db5Var;
    }

    @Override
    public final void run() {
        int i;
        db5 db5Var = this.a;
        yoa yoaVar = db5Var.N1;
        ka5 ka5Var = db5Var.O1;
        if (ka5Var != null && !db5Var.J) {
            be2 be2Var = db5Var.T2;
            if (be2Var != null) {
                i = be2Var.b.schedule_date;
            } else {
                i = db5Var.c4;
            }
            if (i != 0) {
                int currentTime = i - ConnectionsManager.getInstance(db5Var.n1.a).getCurrentTime();
                if (currentTime >= 86400) {
                    ka5Var.l(nd6.G(Math.round(currentTime / 86400.0f), "Days", new Object[0]), false);
                } else {
                    ka5Var.l(hm.j0(Math.abs(currentTime)), false);
                    if (currentTime < 0 && yoaVar.getTag() == null) {
                        yoaVar.setTag(1);
                        yoaVar.l(nd6.M0(2131743061, null), false);
                    }
                }
                db5Var.P1.l(nd6.W(3, i, true), false);
                hm.d3(db5Var.o4, 1000L);
            }
        }
    }
}
