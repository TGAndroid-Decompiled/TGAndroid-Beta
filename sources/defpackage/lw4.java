package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class lw4 implements Runnable {
    public final byte a;
    public final mw4 b;
    public final ow4 c;

    public lw4(mw4 mw4Var, ow4 ow4Var, byte b) {
        this.a = b;
        this.b = mw4Var;
        this.c = ow4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ow4 ow4Var = this.c;
        mw4 mw4Var = this.b;
        switch (b) {
            case 0:
                ru ruVar = mw4Var.c.d;
                ruVar.getClass();
                int S = RecyclerView.S(ow4Var);
                if (S != -1) {
                    ac9 ac9Var = ruVar.U0;
                    if (ac9Var != null) {
                        ac9Var.c(S, ow4Var);
                        return;
                    }
                    bc9 bc9Var = ruVar.V0;
                    if (bc9Var != null) {
                        bc9Var.h(0.0f, 0.0f, S, ow4Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                ru ruVar2 = mw4Var.c.d;
                ruVar2.getClass();
                int S2 = RecyclerView.S(ow4Var);
                if (S2 != -1) {
                    cc9 cc9Var = ruVar2.W0;
                    if (cc9Var != null) {
                        cc9Var.c(S2, ow4Var);
                        return;
                    }
                    dc9 dc9Var = ruVar2.X0;
                    if (dc9Var != null) {
                        dc9Var.mo17h(0.0f, 0.0f, S2, ow4Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
