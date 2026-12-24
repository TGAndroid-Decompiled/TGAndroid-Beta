package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class pj6 extends si9 {
    public final byte a;
    public final ck6 b;

    public pj6(ck6 ck6Var, byte b) {
        this.a = b;
        this.b = ck6Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        boolean z = true;
        ck6 ck6Var = this.b;
        switch (b) {
            case 0:
                if (i == 1 && ck6Var.u0 && ck6Var.v0) {
                    bm.x1(ck6Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            default:
                if (i == 0) {
                    z = false;
                }
                ck6Var.N = z;
                if (!z && ck6Var.I != null) {
                    ck6Var.I = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                ck6 ck6Var = this.b;
                ck6Var.O0(false);
                if (ck6Var.I != null) {
                    ck6Var.K += i2;
                    return;
                }
                return;
            default:
                return;
        }
    }
}
