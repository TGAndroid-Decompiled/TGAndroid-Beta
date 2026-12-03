package defpackage;
public final class ls1 implements Runnable {
    public final bw1 a;

    public ls1(bw1 bw1Var) {
        this.a = bw1Var;
    }

    @Override
    public final void run() {
        String G;
        bw1 bw1Var = this.a;
        s87 s87Var = bw1Var.v5;
        if (s87Var != null && bw1Var.n9 != null) {
            int max = Math.max(0, s87Var.k.ttl_period - (bw1Var.getConnectionsManager().getCurrentTime() - bw1Var.v5.k.date));
            if (max < 86400) {
                G = ol.h0(max, false, true);
            } else {
                G = of6.G(Math.round(max / 86400.0f), "Days", new Object[0]);
            }
            bw1Var.n9.setSubtext(of6.a0(null, null, 2131753838, G));
            ol.e3(bw1Var.o9, 1000L);
        }
    }
}
