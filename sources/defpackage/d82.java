package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class d82 extends lp9 {
    public final byte a;
    public final h82 b;

    public d82(h82 h82Var, byte b) {
        this.a = b;
        this.b = h82Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        eo9 eo9Var;
        byte b = this.a;
        h82 h82Var = this.b;
        boolean z = true;
        switch (b) {
            case 0:
                ew ewVar = h82Var.j0;
                a52 a52Var = h82Var.d;
                if (i == 0) {
                    z = false;
                }
                h82Var.f0 = z;
                if (!z && h82Var.d0 != null) {
                    h82Var.d0 = null;
                }
                if (i == 0) {
                    int p0 = a52Var.p0();
                    int i2 = a52Var.s;
                    if (((a52Var.i3.b[0] - i2) - p0) + i2 < a52Var.N0() && (eo9Var = (eo9) ewVar.N(0)) != null) {
                        View view = eo9Var.a;
                        if (view.getTop() > 0) {
                            ewVar.C0(0, view.getTop(), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                if (i == 1 && h82Var.x0 && h82Var.y0) {
                    a52 a52Var2 = h82Var.d;
                    a52Var2.j(a52Var2.getCurrentFocus());
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 0:
                h82 h82Var = this.b;
                h82Var.x0();
                if (h82Var.d0 != null) {
                    h82Var.e0 += i2;
                }
                h82Var.d.q1(h82Var, i2);
                return;
            default:
                return;
        }
    }
}
