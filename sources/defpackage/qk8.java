package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class qk8 extends lp9 {
    public final boolean a;
    public final wk8 b;

    public qk8(wk8 wk8Var, int i) {
        this.b = wk8Var;
        this.a = i;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        pgb pgbVar;
        wk8 wk8Var = this.b;
        wk8Var.h();
        if (wk8Var.O != null) {
            if (wk8Var.N != null && wk8Var.b()) {
                wk8Var.N.q(false);
                return;
            }
            return;
        }
        dl8 dl8Var = wk8Var.t0;
        if (this.a) {
            pgbVar = dl8Var.c;
        } else {
            pgbVar = dl8Var.b;
        }
        if (pgbVar != null && wk8Var.b()) {
            pgbVar.a();
        }
    }
}
