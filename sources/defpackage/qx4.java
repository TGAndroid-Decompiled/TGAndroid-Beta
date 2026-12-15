package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class qx4 implements Runnable {
    public final byte a;
    public final sx4 b;
    public final ux4 c;

    public qx4(sx4 sx4Var, ux4 ux4Var, byte b) {
        this.a = b;
        this.b = sx4Var;
        this.c = ux4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ux4 ux4Var = this.c;
        sx4 sx4Var = this.b;
        switch (b) {
            case 0:
                cv cvVar = sx4Var.c.d;
                cvVar.getClass();
                int T = RecyclerView.T(ux4Var);
                if (T != -1) {
                    of9 of9Var = cvVar.U0;
                    if (of9Var != null) {
                        of9Var.c(T, ux4Var);
                        return;
                    }
                    pf9 pf9Var = cvVar.V0;
                    if (pf9Var != null) {
                        pf9Var.g(0.0f, 0.0f, T, ux4Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                cv cvVar2 = sx4Var.c.d;
                cvVar2.getClass();
                int T2 = RecyclerView.T(ux4Var);
                if (T2 != -1) {
                    qf9 qf9Var = cvVar2.W0;
                    if (qf9Var != null) {
                        qf9Var.c(T2, ux4Var);
                        return;
                    }
                    rf9 rf9Var = cvVar2.X0;
                    if (rf9Var != null) {
                        rf9Var.mo23g(0.0f, 0.0f, T2, ux4Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
