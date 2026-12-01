package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class a88 extends lc9 {
    public final boolean a;
    public final g88 b;

    public a88(g88 g88Var, int i) {
        this.b = g88Var;
        this.a = i;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        w1b w1bVar;
        g88 g88Var = this.b;
        g88Var.h();
        if (g88Var.L != null) {
            if (g88Var.K != null && g88Var.b()) {
                g88Var.K.o(false);
                return;
            }
            return;
        }
        n88 n88Var = g88Var.q0;
        if (this.a) {
            w1bVar = n88Var.c;
        } else {
            w1bVar = n88Var.b;
        }
        if (w1bVar != null && g88Var.b()) {
            w1bVar.a();
        }
    }
}
