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
        y57 y57Var = cv1Var.v5;
        if (y57Var != null && cv1Var.m9 != null) {
            int max = Math.max(0, y57Var.k.ttl_period - (cv1Var.getConnectionsManager().getCurrentTime() - cv1Var.v5.k.date));
            if (max < 86400) {
                G = gl.h0(max, false, true);
            } else {
                G = sc6.G(Math.round(max / 86400.0f), "Days", new Object[0]);
            }
            cv1Var.m9.setSubtext(sc6.a0(null, null, 2131753838, G));
            gl.e3(cv1Var.n9, 1000L);
        }
    }
}
