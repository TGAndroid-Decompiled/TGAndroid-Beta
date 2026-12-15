package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class lc8 extends vg9 {
    public final boolean a;
    public final rc8 b;

    public lc8(rc8 rc8Var, int i) {
        this.b = rc8Var;
        this.a = i;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        v6b v6bVar;
        rc8 rc8Var = this.b;
        rc8Var.h();
        if (rc8Var.L != null) {
            if (rc8Var.K != null && rc8Var.b()) {
                rc8Var.K.q(false);
                return;
            }
            return;
        }
        yc8 yc8Var = rc8Var.q0;
        if (this.a) {
            v6bVar = yc8Var.c;
        } else {
            v6bVar = yc8Var.b;
        }
        if (v6bVar != null && rc8Var.b()) {
            v6bVar.a();
        }
    }
}
