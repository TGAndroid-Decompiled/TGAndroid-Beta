package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class mw4 implements Runnable {
    public final byte a;
    public final nw4 b;
    public final pw4 c;

    public mw4(nw4 nw4Var, pw4 pw4Var, byte b) {
        this.a = b;
        this.b = nw4Var;
        this.c = pw4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pw4 pw4Var = this.c;
        nw4 nw4Var = this.b;
        switch (b) {
            case 0:
                su suVar = nw4Var.c.d;
                suVar.getClass();
                int S = RecyclerView.S(pw4Var);
                if (S != -1) {
                    ac9 ac9Var = suVar.U0;
                    if (ac9Var != null) {
                        ac9Var.c(S, pw4Var);
                        return;
                    }
                    bc9 bc9Var = suVar.V0;
                    if (bc9Var != null) {
                        bc9Var.h(0.0f, 0.0f, S, pw4Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                su suVar2 = nw4Var.c.d;
                suVar2.getClass();
                int S2 = RecyclerView.S(pw4Var);
                if (S2 != -1) {
                    cc9 cc9Var = suVar2.W0;
                    if (cc9Var != null) {
                        cc9Var.c(S2, pw4Var);
                        return;
                    }
                    dc9 dc9Var = suVar2.X0;
                    if (dc9Var != null) {
                        dc9Var.mo17h(0.0f, 0.0f, S2, pw4Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
