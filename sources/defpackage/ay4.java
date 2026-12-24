package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class ay4 implements Runnable {
    public final byte a;
    public final by4 b;
    public final dy4 c;

    public ay4(by4 by4Var, dy4 dy4Var, byte b) {
        this.a = b;
        this.b = by4Var;
        this.c = dy4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dy4 dy4Var = this.c;
        by4 by4Var = this.b;
        switch (b) {
            case 0:
                cv cvVar = by4Var.c.d;
                cvVar.getClass();
                int U = RecyclerView.U(dy4Var);
                if (U != -1) {
                    ph9 ph9Var = cvVar.U0;
                    if (ph9Var != null) {
                        ph9Var.e(U, dy4Var);
                        return;
                    }
                    qh9 qh9Var = cvVar.V0;
                    if (qh9Var != null) {
                        qh9Var.f(0.0f, 0.0f, U, dy4Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                cv cvVar2 = by4Var.c.d;
                cvVar2.getClass();
                int U2 = RecyclerView.U(dy4Var);
                if (U2 != -1) {
                    rh9 rh9Var = cvVar2.W0;
                    if (rh9Var != null) {
                        rh9Var.e(U2, dy4Var);
                        return;
                    }
                    sh9 sh9Var = cvVar2.X0;
                    if (sh9Var != null) {
                        sh9Var.mo14f(0.0f, 0.0f, U2, dy4Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
