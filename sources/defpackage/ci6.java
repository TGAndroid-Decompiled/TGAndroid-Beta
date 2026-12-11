package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class ci6 extends pf9 {
    public final byte a;
    public final pi6 b;

    public ci6(pi6 pi6Var, byte b) {
        this.a = b;
        this.b = pi6Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        boolean z = true;
        pi6 pi6Var = this.b;
        switch (b) {
            case 0:
                if (i == 1 && pi6Var.u0 && pi6Var.v0) {
                    am.w1(pi6Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            default:
                if (i == 0) {
                    z = false;
                }
                pi6Var.N = z;
                if (!z && pi6Var.I != null) {
                    pi6Var.I = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                pi6 pi6Var = this.b;
                pi6Var.O0(false);
                if (pi6Var.I != null) {
                    pi6Var.K += i2;
                    return;
                }
                return;
            default:
                return;
        }
    }
}
