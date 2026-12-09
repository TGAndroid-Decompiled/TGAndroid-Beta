package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class ob8 extends yf9 {
    public final boolean a;
    public final ub8 b;

    public ob8(ub8 ub8Var, int i) {
        this.b = ub8Var;
        this.a = i;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        j5b j5bVar;
        ub8 ub8Var = this.b;
        ub8Var.h();
        if (ub8Var.L != null) {
            if (ub8Var.K != null && ub8Var.b()) {
                ub8Var.K.r(false);
                return;
            }
            return;
        }
        bc8 bc8Var = ub8Var.q0;
        if (this.a) {
            j5bVar = bc8Var.c;
        } else {
            j5bVar = bc8Var.b;
        }
        if (j5bVar != null && ub8Var.b()) {
            j5bVar.a();
        }
    }
}
