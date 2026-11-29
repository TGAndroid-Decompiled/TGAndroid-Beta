package defpackage;
public final class ls1 implements Runnable {
    public final zv1 a;

    public ls1(zv1 zv1Var) {
        this.a = zv1Var;
    }

    @Override
    public final void run() {
        String G;
        zv1 zv1Var = this.a;
        s67 s67Var = zv1Var.v5;
        if (s67Var != null && zv1Var.m9 != null) {
            int max = Math.max(0, s67Var.k.ttl_period - (zv1Var.getConnectionsManager().getCurrentTime() - zv1Var.v5.k.date));
            if (max < 86400) {
                G = hm.g0(max, false, true);
            } else {
                G = nd6.G(Math.round(max / 86400.0f), "Days", new Object[0]);
            }
            zv1Var.m9.setSubtext(nd6.a0(null, null, 2131753814, G));
            hm.d3(zv1Var.n9, 1000L);
        }
    }
}
