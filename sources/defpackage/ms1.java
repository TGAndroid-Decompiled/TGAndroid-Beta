package defpackage;
public final class ms1 implements Runnable {
    public final zv1 a;

    public ms1(zv1 zv1Var) {
        this.a = zv1Var;
    }

    @Override
    public final void run() {
        String G;
        zv1 zv1Var = this.a;
        fc7 fc7Var = zv1Var.w5;
        if (fc7Var != null && zv1Var.p9 != null) {
            int max = Math.max(0, fc7Var.k.ttl_period - (zv1Var.getConnectionsManager().getCurrentTime() - zv1Var.w5.k.date));
            if (max < 86400) {
                G = bm.h0(max, false, true);
            } else {
                G = wi6.G(Math.round(max / 86400.0f), "Days", new Object[0]);
            }
            zv1Var.p9.setSubtext(wi6.a0(null, null, 2131753839, G));
            bm.h3(zv1Var.q9, 1000L);
        }
    }
}
