package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class hc8 extends rg9 {
    public final boolean a;
    public final nc8 b;

    public hc8(nc8 nc8Var, int i) {
        this.b = nc8Var;
        this.a = i;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        r6b r6bVar;
        nc8 nc8Var = this.b;
        nc8Var.h();
        if (nc8Var.L != null) {
            if (nc8Var.K != null && nc8Var.b()) {
                nc8Var.K.q(false);
                return;
            }
            return;
        }
        uc8 uc8Var = nc8Var.q0;
        if (this.a) {
            r6bVar = uc8Var.c;
        } else {
            r6bVar = uc8Var.b;
        }
        if (r6bVar != null && nc8Var.b()) {
            r6bVar.a();
        }
    }
}
