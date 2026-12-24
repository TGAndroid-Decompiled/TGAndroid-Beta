package defpackage;
public final class iu1 implements Runnable {
    public final yx1 a;

    public iu1(yx1 yx1Var) {
        this.a = yx1Var;
    }

    @Override
    public final void run() {
        String G;
        yx1 yx1Var = this.a;
        fi7 fi7Var = yx1Var.z5;
        if (fi7Var != null && yx1Var.t9 != null) {
            int max = Math.max(0, fi7Var.k.ttl_period - (yx1Var.getConnectionsManager().getCurrentTime() - yx1Var.z5.k.date));
            if (max < 86400) {
                G = cn.h0(max, false, true);
            } else {
                G = xo6.G(Math.round(max / 86400.0f), "Days", new Object[0]);
            }
            yx1Var.t9.setSubtext(xo6.a0(null, null, 2131753807, G));
            cn.h3(yx1Var.u9, 1000L);
        }
    }
}
