package defpackage;
public final class os1 implements Runnable {
    public final yv1 a;

    public os1(yv1 yv1Var) {
        this.a = yv1Var;
    }

    @Override
    public final void run() {
        String G;
        yv1 yv1Var = this.a;
        xa7 xa7Var = yv1Var.A5;
        if (xa7Var != null && yv1Var.u9 != null) {
            int max = Math.max(0, xa7Var.k.ttl_period - (yv1Var.getConnectionsManager().getCurrentTime() - yv1Var.A5.k.date));
            if (max < 86400) {
                G = nm.h0(max, false, true);
            } else {
                G = ki6.G(Math.round(max / 86400.0f), "Days", new Object[0]);
            }
            yv1Var.u9.setSubtext(ki6.a0(null, null, 2131753807, G));
            nm.i3(yv1Var.v9, 1000L);
        }
    }
}
