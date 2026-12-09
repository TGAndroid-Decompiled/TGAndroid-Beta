package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class fx4 implements Runnable {
    public final byte a;
    public final gx4 b;
    public final ix4 c;

    public fx4(gx4 gx4Var, ix4 ix4Var, byte b) {
        this.a = b;
        this.b = gx4Var;
        this.c = ix4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ix4 ix4Var = this.c;
        gx4 gx4Var = this.b;
        switch (b) {
            case 0:
                cv cvVar = gx4Var.c.d;
                cvVar.getClass();
                int S = RecyclerView.S(ix4Var);
                if (S != -1) {
                    ve9 ve9Var = cvVar.U0;
                    if (ve9Var != null) {
                        ve9Var.d(S, ix4Var);
                        return;
                    }
                    we9 we9Var = cvVar.V0;
                    if (we9Var != null) {
                        we9Var.c(0.0f, 0.0f, S, ix4Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                cv cvVar2 = gx4Var.c.d;
                cvVar2.getClass();
                int S2 = RecyclerView.S(ix4Var);
                if (S2 != -1) {
                    xe9 xe9Var = cvVar2.W0;
                    if (xe9Var != null) {
                        xe9Var.d(S2, ix4Var);
                        return;
                    }
                    ye9 ye9Var = cvVar2.X0;
                    if (ye9Var != null) {
                        ye9Var.mo0c(0.0f, 0.0f, S2, ix4Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
