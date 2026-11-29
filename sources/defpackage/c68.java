package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class c68 extends na9 {
    public final boolean a;
    public final i68 b;

    public c68(i68 i68Var, int i) {
        this.b = i68Var;
        this.a = i;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        vza vzaVar;
        i68 i68Var = this.b;
        i68Var.h();
        if (i68Var.L != null) {
            if (i68Var.K != null && i68Var.b()) {
                i68Var.K.o(false);
                return;
            }
            return;
        }
        p68 p68Var = i68Var.q0;
        if (this.a) {
            vzaVar = p68Var.c;
        } else {
            vzaVar = p68Var.b;
        }
        if (vzaVar != null && i68Var.b()) {
            vzaVar.a();
        }
    }
}
