package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class b35 implements Runnable {
    public final byte a;
    public final c35 b;
    public final e35 c;

    public b35(c35 c35Var, e35 e35Var, byte b) {
        this.a = b;
        this.b = c35Var;
        this.c = e35Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e35 e35Var = this.c;
        c35 c35Var = this.b;
        switch (b) {
            case 0:
                ew ewVar = c35Var.c.d;
                ewVar.getClass();
                int U = RecyclerView.U(e35Var);
                if (U != -1) {
                    io9 io9Var = ewVar.X0;
                    if (io9Var != null) {
                        io9Var.d(U, e35Var);
                        return;
                    }
                    jo9 jo9Var = ewVar.Y0;
                    if (jo9Var != null) {
                        jo9Var.f(0.0f, 0.0f, U, e35Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                ew ewVar2 = c35Var.c.d;
                ewVar2.getClass();
                int U2 = RecyclerView.U(e35Var);
                if (U2 != -1) {
                    ko9 ko9Var = ewVar2.Z0;
                    if (ko9Var != null) {
                        ko9Var.d(U2, e35Var);
                        return;
                    }
                    lo9 lo9Var = ewVar2.a1;
                    if (lo9Var != null) {
                        lo9Var.mo4f(0.0f, 0.0f, U2, e35Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
