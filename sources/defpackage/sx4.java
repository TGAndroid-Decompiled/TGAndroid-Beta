package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class sx4 implements Runnable {
    public final byte a;
    public final ux4 b;
    public final wx4 c;

    public sx4(ux4 ux4Var, wx4 wx4Var, byte b) {
        this.a = b;
        this.b = ux4Var;
        this.c = wx4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wx4 wx4Var = this.c;
        ux4 ux4Var = this.b;
        switch (b) {
            case 0:
                cv cvVar = ux4Var.c.d;
                cvVar.getClass();
                int T = RecyclerView.T(wx4Var);
                if (T != -1) {
                    rf9 rf9Var = cvVar.U0;
                    if (rf9Var != null) {
                        rf9Var.c(T, wx4Var);
                        return;
                    }
                    sf9 sf9Var = cvVar.V0;
                    if (sf9Var != null) {
                        sf9Var.g(0.0f, 0.0f, T, wx4Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                cv cvVar2 = ux4Var.c.d;
                cvVar2.getClass();
                int T2 = RecyclerView.T(wx4Var);
                if (T2 != -1) {
                    tf9 tf9Var = cvVar2.W0;
                    if (tf9Var != null) {
                        tf9Var.c(T2, wx4Var);
                        return;
                    }
                    uf9 uf9Var = cvVar2.X0;
                    if (uf9Var != null) {
                        uf9Var.mo4g(0.0f, 0.0f, T2, wx4Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
