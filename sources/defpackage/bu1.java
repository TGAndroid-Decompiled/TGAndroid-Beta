package defpackage;
public final class bu1 implements Runnable {
    public final rx1 a;

    public bu1(rx1 rx1Var) {
        this.a = rx1Var;
    }

    @Override
    public final void run() {
        String G;
        rx1 rx1Var = this.a;
        vh7 vh7Var = rx1Var.A5;
        if (vh7Var != null && rx1Var.u9 != null) {
            int max = Math.max(0, vh7Var.k.ttl_period - (rx1Var.getConnectionsManager().getCurrentTime() - rx1Var.A5.k.date));
            if (max < 86400) {
                G = an.h0(max, false, true);
            } else {
                G = qo6.G(Math.round(max / 86400.0f), "Days", new Object[0]);
            }
            rx1Var.u9.setSubtext(qo6.a0(null, null, 2131753807, G));
            an.i3(rx1Var.v9, 1000L);
        }
    }
}
