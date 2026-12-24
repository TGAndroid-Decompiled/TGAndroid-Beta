package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class be8 extends si9 {
    public final boolean a;
    public final he8 b;

    public be8(he8 he8Var, int i) {
        this.b = he8Var;
        this.a = i;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        r8b r8bVar;
        he8 he8Var = this.b;
        he8Var.h();
        if (he8Var.L != null) {
            if (he8Var.K != null && he8Var.b()) {
                he8Var.K.q(false);
                return;
            }
            return;
        }
        oe8 oe8Var = he8Var.q0;
        if (this.a) {
            r8bVar = oe8Var.c;
        } else {
            r8bVar = oe8Var.b;
        }
        if (r8bVar != null && he8Var.b()) {
            r8bVar.a();
        }
    }
}
