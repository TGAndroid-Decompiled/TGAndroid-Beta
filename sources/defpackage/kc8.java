package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class kc8 extends ug9 {
    public final boolean a;
    public final qc8 b;

    public kc8(qc8 qc8Var, int i) {
        this.b = qc8Var;
        this.a = i;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        u6b u6bVar;
        qc8 qc8Var = this.b;
        qc8Var.h();
        if (qc8Var.L != null) {
            if (qc8Var.K != null && qc8Var.b()) {
                qc8Var.K.q(false);
                return;
            }
            return;
        }
        xc8 xc8Var = qc8Var.q0;
        if (this.a) {
            u6bVar = xc8Var.c;
        } else {
            u6bVar = xc8Var.b;
        }
        if (u6bVar != null && qc8Var.b()) {
            u6bVar.a();
        }
    }
}
