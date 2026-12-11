package defpackage;
public final class us1 implements Runnable {
    public final hw1 a;

    public us1(hw1 hw1Var) {
        this.a = hw1Var;
    }

    @Override
    public final void run() {
        String G;
        hw1 hw1Var = this.a;
        ca7 ca7Var = hw1Var.v5;
        if (ca7Var != null && hw1Var.n9 != null) {
            int max = Math.max(0, ca7Var.k.ttl_period - (hw1Var.getConnectionsManager().getCurrentTime() - hw1Var.v5.k.date));
            if (max < 86400) {
                G = am.h0(max, false, true);
            } else {
                G = jh6.G(Math.round(max / 86400.0f), "Days", new Object[0]);
            }
            hw1Var.n9.setSubtext(jh6.a0(null, null, 2131753839, G));
            am.g3(hw1Var.o9, 1000L);
        }
    }
}
