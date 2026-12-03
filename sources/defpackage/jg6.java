package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class jg6 extends fd9 {
    public final byte a;
    public final wg6 b;

    public jg6(wg6 wg6Var, byte b) {
        this.a = b;
        this.b = wg6Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        boolean z = true;
        wg6 wg6Var = this.b;
        switch (b) {
            case 0:
                if (i == 1 && wg6Var.u0 && wg6Var.v0) {
                    pl.v1(wg6Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            default:
                if (i == 0) {
                    z = false;
                }
                wg6Var.N = z;
                if (!z && wg6Var.I != null) {
                    wg6Var.I = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                wg6 wg6Var = this.b;
                wg6Var.N0(false);
                if (wg6Var.I != null) {
                    wg6Var.K += i2;
                    return;
                }
                return;
            default:
                return;
        }
    }
}
