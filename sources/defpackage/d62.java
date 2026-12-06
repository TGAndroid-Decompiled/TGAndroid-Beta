package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class d62 extends ue9 {
    public final byte a;
    public final h62 b;

    public d62(h62 h62Var, byte b) {
        this.a = b;
        this.b = h62Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        md9 md9Var;
        byte b = this.a;
        h62 h62Var = this.b;
        boolean z = true;
        switch (b) {
            case 0:
                xu xuVar = h62Var.g0;
                b32 b32Var = h62Var.d;
                if (i == 0) {
                    z = false;
                }
                h62Var.c0 = z;
                if (!z && h62Var.a0 != null) {
                    h62Var.a0 = null;
                }
                if (i == 0) {
                    int q0 = b32Var.q0();
                    int i2 = b32Var.s;
                    if (((b32Var.f3.b[0] - i2) - q0) + i2 < b32Var.N0() && (md9Var = (md9) xuVar.L(0)) != null) {
                        View view = md9Var.a;
                        if (view.getTop() > 0) {
                            xuVar.A0(0, view.getTop(), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                if (i == 1 && h62Var.u0 && h62Var.v0) {
                    b32 b32Var2 = h62Var.d;
                    b32Var2.j(b32Var2.getCurrentFocus());
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 0:
                h62 h62Var = this.b;
                h62Var.w0();
                if (h62Var.a0 != null) {
                    h62Var.b0 += i2;
                }
                h62Var.d.q1(h62Var, i2);
                return;
            default:
                return;
        }
    }
}
