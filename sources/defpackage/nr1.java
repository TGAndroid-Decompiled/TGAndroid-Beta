package defpackage;
public final class nr1 implements Runnable {
    public final cv1 a;

    public nr1(cv1 cv1Var) {
        this.a = cv1Var;
    }

    @Override
    public final void run() {
        String G;
        cv1 cv1Var = this.a;
        a77 a77Var = cv1Var.v5;
        if (a77Var != null && cv1Var.n9 != null) {
            int max = Math.max(0, a77Var.k.ttl_period - (cv1Var.getConnectionsManager().getCurrentTime() - cv1Var.v5.k.date));
            if (max < 86400) {
                G = hl.h0(max, false, true);
            } else {
                G = xd6.G(Math.round(max / 86400.0f), "Days", new Object[0]);
            }
            cv1Var.n9.setSubtext(xd6.a0(null, null, 2131753838, G));
            hl.e3(cv1Var.o9, 1000L);
        }
    }
}
