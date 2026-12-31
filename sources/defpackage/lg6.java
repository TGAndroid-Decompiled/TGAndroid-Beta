package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class lg6 extends hc9 {
    public final byte a;
    public final vg6 b;

    public lg6(vg6 vg6Var, byte b) {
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
                if (i == 1 && vg6Var.x0 && vg6Var.y0) {
                    pm.x1(vg6Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            default:
                if (i == 0) {
                    z = false;
                }
                vg6Var.Q = z;
                if (!z && vg6Var.L != null) {
                    vg6Var.L = null;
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
                vg6Var.V0(false);
                if (vg6Var.L != null) {
                    vg6Var.N += i2;
                    return;
                }
                return;
            default:
                return;
        }
    }
}
