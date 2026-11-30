package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class t58 extends da9 {
    public final boolean a;
    public final z58 b;

    public t58(z58 z58Var, int i) {
        this.b = z58Var;
        this.a = i;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        nza nzaVar;
        z58 z58Var = this.b;
        z58Var.h();
        if (z58Var.L != null) {
            if (z58Var.K != null && z58Var.b()) {
                z58Var.K.o(false);
                return;
            }
            return;
        }
        g68 g68Var = z58Var.q0;
        if (this.a) {
            nzaVar = g68Var.c;
        } else {
            nzaVar = g68Var.b;
        }
        if (nzaVar != null && z58Var.b()) {
            nzaVar.a();
        }
    }
}
