package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
public final class q52 extends na9 {
    public final byte a;
    public final t52 b;

    public q52(t52 t52Var, byte b) {
        this.a = b;
        this.b = t52Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        e99 e99Var;
        byte b = this.a;
        t52 t52Var = this.b;
        boolean z = true;
        switch (b) {
            case 0:
                fv fvVar = t52Var.M;
                if (i == 0) {
                    z = false;
                }
                t52Var.I = z;
                if (!z && t52Var.G != null) {
                    t52Var.G = null;
                }
                if (i == 0) {
                    int L = hm.L(13.0f);
                    o22 o22Var = t52Var.b;
                    int i2 = o22Var.t0;
                    if (((o22Var.Y3[0] - i2) - L) + i2 < a.getCurrentActionBarHeight() && (e99Var = (e99) fvVar.L(0)) != null) {
                        View view = e99Var.a;
                        if (view.getTop() > 0) {
                            fvVar.y0(0, view.getTop(), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                if (i == 1 && t52Var.d0 && t52Var.e0) {
                    hm.t1(t52Var.b.getCurrentFocus());
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 0:
                t52 t52Var = this.b;
                t52Var.h0();
                if (t52Var.G != null) {
                    t52Var.H += i2;
                }
                t52Var.b.I1(t52Var, i2);
                return;
            default:
                return;
        }
    }
}
