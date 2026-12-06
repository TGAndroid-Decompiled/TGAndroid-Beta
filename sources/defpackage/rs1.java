package defpackage;
public final class rs1 implements Runnable {
    public final gw1 a;

    public rs1(gw1 gw1Var) {
        this.a = gw1Var;
    }

    @Override
    public final void run() {
        String G;
        gw1 gw1Var = this.a;
        k97 k97Var = gw1Var.v5;
        if (k97Var != null && gw1Var.n9 != null) {
            int max = Math.max(0, k97Var.k.ttl_period - (gw1Var.getConnectionsManager().getCurrentTime() - gw1Var.v5.k.date));
            if (max < 86400) {
                G = ul.h0(max, false, true);
            } else {
                G = fg6.G(Math.round(max / 86400.0f), "Days", new Object[0]);
            }
            gw1Var.n9.setSubtext(fg6.a0(null, null, 2131753838, G));
            ul.f3(gw1Var.o9, 1000L);
        }
    }
}
