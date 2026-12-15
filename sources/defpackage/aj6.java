package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class aj6 extends ug9 {
    public final byte a;
    public final nj6 b;

    public aj6(nj6 nj6Var, byte b) {
        this.a = b;
        this.b = nj6Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        boolean z = true;
        nj6 nj6Var = this.b;
        switch (b) {
            case 0:
                if (i == 1 && nj6Var.u0 && nj6Var.v0) {
                    bm.w1(nj6Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            default:
                if (i == 0) {
                    z = false;
                }
                nj6Var.N = z;
                if (!z && nj6Var.I != null) {
                    nj6Var.I = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                nj6 nj6Var = this.b;
                nj6Var.O0(false);
                if (nj6Var.I != null) {
                    nj6Var.K += i2;
                    return;
                }
                return;
            default:
                return;
        }
    }
}
