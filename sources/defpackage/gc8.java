package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class gc8 extends ag9 {
    public final boolean a;
    public final mc8 b;

    public gc8(mc8 mc8Var, int i) {
        this.b = mc8Var;
        this.a = i;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        f5b f5bVar;
        mc8 mc8Var = this.b;
        mc8Var.h();
        if (mc8Var.O != null) {
            if (mc8Var.N != null && mc8Var.b()) {
                mc8Var.N.q(false);
                return;
            }
            return;
        }
        uc8 uc8Var = mc8Var.t0;
        if (this.a) {
            f5bVar = uc8Var.c;
        } else {
            f5bVar = uc8Var.b;
        }
        if (f5bVar != null && mc8Var.b()) {
            f5bVar.a();
        }
    }
}
