package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class di6 extends yf9 {
    public final byte a;
    public final qi6 b;

    public di6(qi6 qi6Var, byte b) {
        this.a = b;
        this.b = qi6Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        boolean z = true;
        qi6 qi6Var = this.b;
        switch (b) {
            case 0:
                if (i == 1 && qi6Var.u0 && qi6Var.v0) {
                    bm.w1(qi6Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            default:
                if (i == 0) {
                    z = false;
                }
                qi6Var.N = z;
                if (!z && qi6Var.I != null) {
                    qi6Var.I = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                qi6 qi6Var = this.b;
                qi6Var.N0(false);
                if (qi6Var.I != null) {
                    qi6Var.K += i2;
                    return;
                }
                return;
            default:
                return;
        }
    }
}
