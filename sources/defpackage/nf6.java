package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class nf6 extends pc9 {
    public final byte a;
    public final ag6 b;

    public nf6(ag6 ag6Var, byte b) {
        this.a = b;
        this.b = ag6Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        boolean z = true;
        ag6 ag6Var = this.b;
        switch (b) {
            case 0:
                if (i == 1 && ag6Var.u0 && ag6Var.v0) {
                    gl.u1(ag6Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            default:
                if (i == 0) {
                    z = false;
                }
                ag6Var.N = z;
                if (!z && ag6Var.I != null) {
                    ag6Var.I = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                ag6 ag6Var = this.b;
                ag6Var.N0(false);
                if (ag6Var.I != null) {
                    ag6Var.K += i2;
                    return;
                }
                return;
            default:
                return;
        }
    }
}
