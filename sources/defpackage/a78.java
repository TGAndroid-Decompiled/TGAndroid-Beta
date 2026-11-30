package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class a78 extends kb9 {
    public final boolean a;
    public final g78 b;

    public a78(g78 g78Var, int i) {
        this.b = g78Var;
        this.a = i;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        v0b v0bVar;
        g78 g78Var = this.b;
        g78Var.h();
        if (g78Var.L != null) {
            if (g78Var.K != null && g78Var.b()) {
                g78Var.K.o(false);
                return;
            }
            return;
        }
        n78 n78Var = g78Var.q0;
        if (this.a) {
            v0bVar = n78Var.c;
        } else {
            v0bVar = n78Var.b;
        }
        if (v0bVar != null && g78Var.b()) {
            v0bVar.a();
        }
    }
}
