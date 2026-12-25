package defpackage;
public final class gu1 implements Runnable {
    public final wx1 a;

    public gu1(wx1 wx1Var) {
        this.a = wx1Var;
    }

    @Override
    public final void run() {
        String G;
        wx1 wx1Var = this.a;
        qh7 qh7Var = wx1Var.z5;
        if (qh7Var != null && wx1Var.t9 != null) {
            int max = Math.max(0, qh7Var.k.ttl_period - (wx1Var.getConnectionsManager().getCurrentTime() - wx1Var.z5.k.date));
            if (max < 86400) {
                G = cn.h0(max, false, true);
            } else {
                G = uo6.G(Math.round(max / 86400.0f), "Days", new Object[0]);
            }
            wx1Var.t9.setSubtext(uo6.a0(null, null, 2131753807, G));
            cn.h3(wx1Var.u9, 1000L);
        }
    }
}
