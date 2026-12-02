package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class ig6 extends fd9 {
    public final byte a;
    public final vg6 b;

    public ig6(vg6 vg6Var, byte b) {
        this.a = b;
        this.b = vg6Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        boolean z = true;
        vg6 vg6Var = this.b;
        switch (b) {
            case 0:
                if (i == 1 && vg6Var.u0 && vg6Var.v0) {
                    ol.u1(vg6Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            default:
                if (i == 0) {
                    z = false;
                }
                vg6Var.N = z;
                if (!z && vg6Var.I != null) {
                    vg6Var.I = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                vg6 vg6Var = this.b;
                vg6Var.N0(false);
                if (vg6Var.I != null) {
                    vg6Var.K += i2;
                    return;
                }
                return;
            default:
                return;
        }
    }
}
