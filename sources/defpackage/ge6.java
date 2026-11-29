package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class ge6 extends na9 {
    public final byte a;
    public final te6 b;

    public ge6(te6 te6Var, byte b) {
        this.a = b;
        this.b = te6Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        boolean z = true;
        te6 te6Var = this.b;
        switch (b) {
            case 0:
                if (i == 1 && te6Var.u0 && te6Var.v0) {
                    hm.t1(te6Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            default:
                if (i == 0) {
                    z = false;
                }
                te6Var.N = z;
                if (!z && te6Var.I != null) {
                    te6Var.I = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                te6 te6Var = this.b;
                te6Var.N0(false);
                if (te6Var.I != null) {
                    te6Var.K += i2;
                    return;
                }
                return;
            default:
                return;
        }
    }
}
