package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class hg6 extends ed9 {
    public final byte a;
    public final ug6 b;

    public hg6(ug6 ug6Var, byte b) {
        this.a = b;
        this.b = ug6Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        boolean z = true;
        ug6 ug6Var = this.b;
        switch (b) {
            case 0:
                if (i == 1 && ug6Var.u0 && ug6Var.v0) {
                    ol.u1(ug6Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            default:
                if (i == 0) {
                    z = false;
                }
                ug6Var.N = z;
                if (!z && ug6Var.I != null) {
                    ug6Var.I = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                ug6 ug6Var = this.b;
                ug6Var.N0(false);
                if (ug6Var.I != null) {
                    ug6Var.K += i2;
                    return;
                }
                return;
            default:
                return;
        }
    }
}
