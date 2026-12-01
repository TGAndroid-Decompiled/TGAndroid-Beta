package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class d88 extends oc9 {
    public final boolean a;
    public final j88 b;

    public d88(j88 j88Var, int i) {
        this.b = j88Var;
        this.a = i;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        z1b z1bVar;
        j88 j88Var = this.b;
        j88Var.h();
        if (j88Var.L != null) {
            if (j88Var.K != null && j88Var.b()) {
                j88Var.K.o(false);
                return;
            }
            return;
        }
        q88 q88Var = j88Var.q0;
        if (this.a) {
            z1bVar = q88Var.c;
        } else {
            z1bVar = q88Var.b;
        }
        if (z1bVar != null && j88Var.b()) {
            z1bVar.a();
        }
    }
}
