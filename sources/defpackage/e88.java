package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class e88 extends pc9 {
    public final boolean a;
    public final k88 b;

    public e88(k88 k88Var, int i) {
        this.b = k88Var;
        this.a = i;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        a2b a2bVar;
        k88 k88Var = this.b;
        k88Var.h();
        if (k88Var.L != null) {
            if (k88Var.K != null && k88Var.b()) {
                k88Var.K.o(false);
                return;
            }
            return;
        }
        r88 r88Var = k88Var.q0;
        if (this.a) {
            a2bVar = r88Var.c;
        } else {
            a2bVar = r88Var.b;
        }
        if (a2bVar != null && k88Var.b()) {
            a2bVar.a();
        }
    }
}
