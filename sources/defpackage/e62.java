package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class e62 extends pf9 {
    public final byte a;
    public final i62 b;

    public e62(i62 i62Var, byte b) {
        this.a = b;
        this.b = i62Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        ie9 ie9Var;
        byte b = this.a;
        i62 i62Var = this.b;
        boolean z = true;
        switch (b) {
            case 0:
                bv bvVar = i62Var.g0;
                b32 b32Var = i62Var.d;
                if (i == 0) {
                    z = false;
                }
                i62Var.c0 = z;
                if (!z && i62Var.a0 != null) {
                    i62Var.a0 = null;
                }
                if (i == 0) {
                    int q0 = b32Var.q0();
                    int i2 = b32Var.s;
                    if (((b32Var.f3.b[0] - i2) - q0) + i2 < b32Var.N0() && (ie9Var = (ie9) bvVar.L(0)) != null) {
                        View view = ie9Var.a;
                        if (view.getTop() > 0) {
                            bvVar.A0(0, view.getTop(), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                if (i == 1 && i62Var.u0 && i62Var.v0) {
                    b32 b32Var2 = i62Var.d;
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
                i62 i62Var = this.b;
                i62Var.w0();
                if (i62Var.a0 != null) {
                    i62Var.b0 += i2;
                }
                i62Var.d.q1(i62Var, i2);
                return;
            default:
                return;
        }
    }
}
