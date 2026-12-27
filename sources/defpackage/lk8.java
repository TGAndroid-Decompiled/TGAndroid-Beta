package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class lk8 extends fp9 {
    public final boolean a;
    public final rk8 b;

    public lk8(rk8 rk8Var, int i) {
        this.b = rk8Var;
        this.a = i;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        jgb jgbVar;
        rk8 rk8Var = this.b;
        rk8Var.h();
        if (rk8Var.O != null) {
            if (rk8Var.N != null && rk8Var.b()) {
                rk8Var.N.q(false);
                return;
            }
            return;
        }
        yk8 yk8Var = rk8Var.t0;
        if (this.a) {
            jgbVar = yk8Var.c;
        } else {
            jgbVar = yk8Var.b;
        }
        if (jgbVar != null && rk8Var.b()) {
            jgbVar.a();
        }
    }
}
