package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class dx4 implements Runnable {
    public final byte a;
    public final ex4 b;
    public final gx4 c;

    public dx4(ex4 ex4Var, gx4 gx4Var, byte b) {
        this.a = b;
        this.b = ex4Var;
        this.c = gx4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gx4 gx4Var = this.c;
        ex4 ex4Var = this.b;
        switch (b) {
            case 0:
                bv bvVar = ex4Var.c.d;
                bvVar.getClass();
                int S = RecyclerView.S(gx4Var);
                if (S != -1) {
                    me9 me9Var = bvVar.U0;
                    if (me9Var != null) {
                        me9Var.d(S, gx4Var);
                        return;
                    }
                    ne9 ne9Var = bvVar.V0;
                    if (ne9Var != null) {
                        ne9Var.c(0.0f, 0.0f, S, gx4Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                bv bvVar2 = ex4Var.c.d;
                bvVar2.getClass();
                int S2 = RecyclerView.S(gx4Var);
                if (S2 != -1) {
                    oe9 oe9Var = bvVar2.W0;
                    if (oe9Var != null) {
                        oe9Var.d(S2, gx4Var);
                        return;
                    }
                    pe9 pe9Var = bvVar2.X0;
                    if (pe9Var != null) {
                        pe9Var.mo14c(0.0f, 0.0f, S2, gx4Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
