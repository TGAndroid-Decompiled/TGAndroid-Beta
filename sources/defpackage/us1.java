package defpackage;
public final class us1 implements Runnable {
    public final gw1 a;

    public us1(gw1 gw1Var) {
        this.a = gw1Var;
    }

    @Override
    public final void run() {
        String G;
        gw1 gw1Var = this.a;
        db7 db7Var = gw1Var.v5;
        if (db7Var != null && gw1Var.n9 != null) {
            int max = Math.max(0, db7Var.k.ttl_period - (gw1Var.getConnectionsManager().getCurrentTime() - gw1Var.v5.k.date));
            if (max < 86400) {
                G = bm.h0(max, false, true);
            } else {
                G = ki6.G(Math.round(max / 86400.0f), "Days", new Object[0]);
            }
            gw1Var.n9.setSubtext(ki6.a0(null, null, 2131753839, G));
            bm.g3(gw1Var.o9, 1000L);
        }
    }
}
