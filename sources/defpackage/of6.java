package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class of6 extends oc9 {
    public final byte a;
    public final bg6 b;

    public of6(bg6 bg6Var, byte b) {
        this.a = b;
        this.b = bg6Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        boolean z = true;
        bg6 bg6Var = this.b;
        switch (b) {
            case 0:
                if (i == 1 && bg6Var.u0 && bg6Var.v0) {
                    gl.u1(bg6Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            default:
                if (i == 0) {
                    z = false;
                }
                bg6Var.N = z;
                if (!z && bg6Var.I != null) {
                    bg6Var.I = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                bg6 bg6Var = this.b;
                bg6Var.M0(false);
                if (bg6Var.I != null) {
                    bg6Var.K += i2;
                    return;
                }
                return;
            default:
                return;
        }
    }
}
