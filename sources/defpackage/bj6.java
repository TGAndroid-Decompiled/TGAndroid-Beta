package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class bj6 extends vg9 {
    public final byte a;
    public final oj6 b;

    public bj6(oj6 oj6Var, byte b) {
        this.a = b;
        this.b = oj6Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        boolean z = true;
        oj6 oj6Var = this.b;
        switch (b) {
            case 0:
                if (i == 1 && oj6Var.u0 && oj6Var.v0) {
                    bm.w1(oj6Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            default:
                if (i == 0) {
                    z = false;
                }
                oj6Var.N = z;
                if (!z && oj6Var.I != null) {
                    oj6Var.I = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                oj6 oj6Var = this.b;
                oj6Var.O0(false);
                if (oj6Var.I != null) {
                    oj6Var.K += i2;
                    return;
                }
                return;
            default:
                return;
        }
    }
}
