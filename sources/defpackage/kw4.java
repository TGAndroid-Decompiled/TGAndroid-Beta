package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class kw4 implements Runnable {
    public final byte a;
    public final lw4 b;
    public final nw4 c;

    public kw4(lw4 lw4Var, nw4 nw4Var, byte b) {
        this.a = b;
        this.b = lw4Var;
        this.c = nw4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nw4 nw4Var = this.c;
        lw4 lw4Var = this.b;
        switch (b) {
            case 0:
                ru ruVar = lw4Var.c.d;
                ruVar.getClass();
                int S = RecyclerView.S(nw4Var);
                if (S != -1) {
                    zb9 zb9Var = ruVar.U0;
                    if (zb9Var != null) {
                        zb9Var.c(S, nw4Var);
                        return;
                    }
                    ac9 ac9Var = ruVar.V0;
                    if (ac9Var != null) {
                        ac9Var.h(0.0f, 0.0f, S, nw4Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                ru ruVar2 = lw4Var.c.d;
                ruVar2.getClass();
                int S2 = RecyclerView.S(nw4Var);
                if (S2 != -1) {
                    bc9 bc9Var = ruVar2.W0;
                    if (bc9Var != null) {
                        bc9Var.c(S2, nw4Var);
                        return;
                    }
                    cc9 cc9Var = ruVar2.X0;
                    if (cc9Var != null) {
                        cc9Var.mo17h(0.0f, 0.0f, S2, nw4Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
