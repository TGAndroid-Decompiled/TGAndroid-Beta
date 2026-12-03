package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class t88 extends ed9 {
    public final boolean a;
    public final z88 b;

    public t88(z88 z88Var, int i) {
        this.b = z88Var;
        this.a = i;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        s2b s2bVar;
        z88 z88Var = this.b;
        z88Var.h();
        if (z88Var.L != null) {
            if (z88Var.K != null && z88Var.b()) {
                z88Var.K.o(false);
                return;
            }
            return;
        }
        g98 g98Var = z88Var.q0;
        if (this.a) {
            s2bVar = g98Var.c;
        } else {
            s2bVar = g98Var.b;
        }
        if (s2bVar != null && z88Var.b()) {
            s2bVar.a();
        }
    }
}
