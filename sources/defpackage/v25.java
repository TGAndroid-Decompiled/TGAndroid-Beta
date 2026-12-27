package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class v25 implements Runnable {
    public final byte a;
    public final w25 b;
    public final y25 c;

    public v25(w25 w25Var, y25 y25Var, byte b) {
        this.a = b;
        this.b = w25Var;
        this.c = y25Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y25 y25Var = this.c;
        w25 w25Var = this.b;
        switch (b) {
            case 0:
                cw cwVar = w25Var.c.d;
                cwVar.getClass();
                int U = RecyclerView.U(y25Var);
                if (U != -1) {
                    co9 co9Var = cwVar.X0;
                    if (co9Var != null) {
                        co9Var.e(U, y25Var);
                        return;
                    }
                    do9 do9Var = cwVar.Y0;
                    if (do9Var != null) {
                        do9Var.d(0.0f, 0.0f, U, y25Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                cw cwVar2 = w25Var.c.d;
                cwVar2.getClass();
                int U2 = RecyclerView.U(y25Var);
                if (U2 != -1) {
                    eo9 eo9Var = cwVar2.Z0;
                    if (eo9Var != null) {
                        eo9Var.e(U2, y25Var);
                        return;
                    }
                    fo9 fo9Var = cwVar2.a1;
                    if (fo9Var != null) {
                        fo9Var.mo9d(0.0f, 0.0f, U2, y25Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
