package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class pj8 extends lo9 {
    public final boolean a;
    public final vj8 b;

    public pj8(vj8 vj8Var, int i) {
        this.b = vj8Var;
        this.a = i;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        qfb qfbVar;
        vj8 vj8Var = this.b;
        vj8Var.h();
        if (vj8Var.O != null) {
            if (vj8Var.N != null && vj8Var.b()) {
                vj8Var.N.q(false);
                return;
            }
            return;
        }
        ck8 ck8Var = vj8Var.t0;
        if (this.a) {
            qfbVar = ck8Var.c;
        } else {
            qfbVar = ck8Var.b;
        }
        if (qfbVar != null && vj8Var.b()) {
            qfbVar.a();
        }
    }
}
