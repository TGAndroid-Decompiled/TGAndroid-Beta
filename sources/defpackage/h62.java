package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class h62 extends yf9 {
    public final byte a;
    public final l62 b;

    public h62(l62 l62Var, byte b) {
        this.a = b;
        this.b = l62Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        re9 re9Var;
        byte b = this.a;
        l62 l62Var = this.b;
        boolean z = true;
        switch (b) {
            case 0:
                cv cvVar = l62Var.g0;
                f32 f32Var = l62Var.d;
                if (i == 0) {
                    z = false;
                }
                l62Var.c0 = z;
                if (!z && l62Var.a0 != null) {
                    l62Var.a0 = null;
                }
                if (i == 0) {
                    int q0 = f32Var.q0();
                    int i2 = f32Var.s;
                    if (((f32Var.f3.b[0] - i2) - q0) + i2 < f32Var.N0() && (re9Var = (re9) cvVar.L(0)) != null) {
                        View view = re9Var.a;
                        if (view.getTop() > 0) {
                            cvVar.A0(0, view.getTop(), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                if (i == 1 && l62Var.u0 && l62Var.v0) {
                    f32 f32Var2 = l62Var.d;
                    f32Var2.j(f32Var2.getCurrentFocus());
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 0:
                l62 l62Var = this.b;
                l62Var.w0();
                if (l62Var.a0 != null) {
                    l62Var.b0 += i2;
                }
                l62Var.d.q1(l62Var, i2);
                return;
            default:
                return;
        }
    }
}
