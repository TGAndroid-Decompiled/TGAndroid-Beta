package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class fb8 extends pf9 {
    public final boolean a;
    public final lb8 b;

    public fb8(lb8 lb8Var, int i) {
        this.b = lb8Var;
        this.a = i;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        f5b f5bVar;
        lb8 lb8Var = this.b;
        lb8Var.h();
        if (lb8Var.L != null) {
            if (lb8Var.K != null && lb8Var.b()) {
                lb8Var.K.p(false);
                return;
            }
            return;
        }
        sb8 sb8Var = lb8Var.q0;
        if (this.a) {
            f5bVar = sb8Var.c;
        } else {
            f5bVar = sb8Var.b;
        }
        if (f5bVar != null && lb8Var.b()) {
            f5bVar.a();
        }
    }
}
