package defpackage;
public final class ms1 implements Runnable {
    public final cw1 a;

    public ms1(cw1 cw1Var) {
        this.a = cw1Var;
    }

    @Override
    public final void run() {
        String G;
        cw1 cw1Var = this.a;
        u87 u87Var = cw1Var.v5;
        if (u87Var != null && cw1Var.n9 != null) {
            int max = Math.max(0, u87Var.k.ttl_period - (cw1Var.getConnectionsManager().getCurrentTime() - cw1Var.v5.k.date));
            if (max < 86400) {
                G = pl.h0(max, false, true);
            } else {
                G = qf6.G(Math.round(max / 86400.0f), "Days", new Object[0]);
            }
            cw1Var.n9.setSubtext(qf6.a0(null, null, 2131753838, G));
            pl.f3(cw1Var.o9, 1000L);
        }
    }
}
