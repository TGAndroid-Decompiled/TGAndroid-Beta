package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class b82 extends lo9 {
    public final byte a;
    public final f82 b;

    public b82(f82 f82Var, byte b) {
        this.a = b;
        this.b = f82Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        en9 en9Var;
        byte b = this.a;
        f82 f82Var = this.b;
        boolean z = true;
        switch (b) {
            case 0:
                ew ewVar = f82Var.j0;
                y42 y42Var = f82Var.d;
                if (i == 0) {
                    z = false;
                }
                f82Var.f0 = z;
                if (!z && f82Var.d0 != null) {
                    f82Var.d0 = null;
                }
                if (i == 0) {
                    int p0 = y42Var.p0();
                    int i2 = y42Var.s;
                    if (((y42Var.i3.b[0] - i2) - p0) + i2 < y42Var.N0() && (en9Var = (en9) ewVar.N(0)) != null) {
                        View view = en9Var.a;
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
                if (i == 1 && f82Var.x0 && f82Var.y0) {
                    y42 y42Var2 = f82Var.d;
                    y42Var2.j(y42Var2.getCurrentFocus());
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 0:
                f82 f82Var = this.b;
                f82Var.x0();
                if (f82Var.d0 != null) {
                    f82Var.e0 += i2;
                }
                f82Var.d.q1(f82Var, i2);
                return;
            default:
                return;
        }
    }
}
