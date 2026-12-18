package defpackage;
public final class mt1 implements Runnable {
    public final zw1 a;

    public mt1(zw1 zw1Var) {
        this.a = zw1Var;
    }

    @Override
    public final void run() {
        String G;
        zw1 zw1Var = this.a;
        ug7 ug7Var = zw1Var.y5;
        if (ug7Var != null && zw1Var.r9 != null) {
            int max = Math.max(0, ug7Var.k.ttl_period - (zw1Var.getConnectionsManager().getCurrentTime() - zw1Var.y5.k.date));
            if (max < 86400) {
                G = cm.h0(max, false, true);
            } else {
                G = on6.G(Math.round(max / 86400.0f), "Days", new Object[0]);
            }
            zw1Var.r9.setSubtext(on6.a0(null, null, 2131753839, G));
            cm.g3(zw1Var.s9, 1000L);
        }
    }
}
