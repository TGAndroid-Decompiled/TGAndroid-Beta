package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class nc8 extends xg9 {
    public final boolean a;
    public final tc8 b;

    public nc8(tc8 tc8Var, int i) {
        this.b = tc8Var;
        this.a = i;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        x6b x6bVar;
        tc8 tc8Var = this.b;
        tc8Var.h();
        if (tc8Var.L != null) {
            if (tc8Var.K != null && tc8Var.b()) {
                tc8Var.K.q(false);
                return;
            }
            return;
        }
        ad8 ad8Var = tc8Var.q0;
        if (this.a) {
            x6bVar = ad8Var.c;
        } else {
            x6bVar = ad8Var.b;
        }
        if (x6bVar != null && tc8Var.b()) {
            x6bVar.a();
        }
    }
}
