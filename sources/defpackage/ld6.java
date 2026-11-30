package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class ld6 extends da9 {
    public final byte a;
    public final yd6 b;

    public ld6(yd6 yd6Var, byte b) {
        this.a = b;
        this.b = yd6Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        boolean z = true;
        yd6 yd6Var = this.b;
        switch (b) {
            case 0:
                if (i == 1 && yd6Var.u0 && yd6Var.v0) {
                    gl.u1(yd6Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            default:
                if (i == 0) {
                    z = false;
                }
                yd6Var.N = z;
                if (!z && yd6Var.I != null) {
                    yd6Var.I = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                yd6 yd6Var = this.b;
                yd6Var.M0(false);
                if (yd6Var.I != null) {
                    yd6Var.K += i2;
                    return;
                }
                return;
            default:
                return;
        }
    }
}
