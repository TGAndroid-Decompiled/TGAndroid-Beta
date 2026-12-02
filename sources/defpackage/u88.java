package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class u88 extends fd9 {
    public final boolean a;
    public final a98 b;

    public u88(a98 a98Var, int i) {
        this.b = a98Var;
        this.a = i;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        t2b t2bVar;
        a98 a98Var = this.b;
        a98Var.h();
        if (a98Var.L != null) {
            if (a98Var.K != null && a98Var.b()) {
                a98Var.K.o(false);
                return;
            }
            return;
        }
        h98 h98Var = a98Var.q0;
        if (this.a) {
            t2bVar = h98Var.c;
        } else {
            t2bVar = h98Var.b;
        }
        if (t2bVar != null && a98Var.b()) {
            t2bVar.a();
        }
    }
}
