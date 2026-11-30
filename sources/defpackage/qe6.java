package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class qe6 extends kb9 {
    public final byte a;
    public final df6 b;

    public qe6(df6 df6Var, byte b) {
        this.a = b;
        this.b = df6Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        boolean z = true;
        df6 df6Var = this.b;
        switch (b) {
            case 0:
                if (i == 1 && df6Var.u0 && df6Var.v0) {
                    hl.u1(df6Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            default:
                if (i == 0) {
                    z = false;
                }
                df6Var.N = z;
                if (!z && df6Var.I != null) {
                    df6Var.I = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                df6 df6Var = this.b;
                df6Var.M0(false);
                if (df6Var.I != null) {
                    df6Var.K += i2;
                    return;
                }
                return;
            default:
                return;
        }
    }
}
