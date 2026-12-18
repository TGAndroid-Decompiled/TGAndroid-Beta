package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class g72 extends sn9 {
    public final byte a;
    public final k72 b;

    public g72(k72 k72Var, byte b) {
        this.a = b;
        this.b = k72Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        lm9 lm9Var;
        byte b = this.a;
        k72 k72Var = this.b;
        boolean z = true;
        switch (b) {
            case 0:
                ev evVar = k72Var.j0;
                d42 d42Var = k72Var.d;
                if (i == 0) {
                    z = false;
                }
                k72Var.f0 = z;
                if (!z && k72Var.d0 != null) {
                    k72Var.d0 = null;
                }
                if (i == 0) {
                    int p0 = d42Var.p0();
                    int i2 = d42Var.s;
                    if (((d42Var.i3.b[0] - i2) - p0) + i2 < d42Var.N0() && (lm9Var = (lm9) evVar.N(0)) != null) {
                        View view = lm9Var.a;
                        if (view.getTop() > 0) {
                            evVar.C0(0, view.getTop(), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                if (i == 1 && k72Var.x0 && k72Var.y0) {
                    d42 d42Var2 = k72Var.d;
                    d42Var2.j(d42Var2.getCurrentFocus());
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 0:
                k72 k72Var = this.b;
                k72Var.w0();
                if (k72Var.d0 != null) {
                    k72Var.e0 += i2;
                }
                k72Var.d.q1(k72Var, i2);
                return;
            default:
                return;
        }
    }
}
