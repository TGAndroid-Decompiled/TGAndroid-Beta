package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class dj8 extends sn9 {
    public final boolean a;
    public final jj8 b;

    public dj8(jj8 jj8Var, int i) {
        this.b = jj8Var;
        this.a = i;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        reb rebVar;
        jj8 jj8Var = this.b;
        jj8Var.h();
        if (jj8Var.O != null) {
            if (jj8Var.N != null && jj8Var.b()) {
                jj8Var.N.q(false);
                return;
            }
            return;
        }
        qj8 qj8Var = jj8Var.t0;
        if (this.a) {
            rebVar = qj8Var.c;
        } else {
            rebVar = qj8Var.b;
        }
        if (rebVar != null && jj8Var.b()) {
            rebVar.a();
        }
    }
}
