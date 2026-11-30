package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
public final class u42 extends da9 {
    public final byte a;
    public final x42 b;

    public u42(x42 x42Var, byte b) {
        this.a = b;
        this.b = x42Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        v89 v89Var;
        byte b = this.a;
        x42 x42Var = this.b;
        boolean z = true;
        switch (b) {
            case 0:
                fu fuVar = x42Var.M;
                if (i == 0) {
                    z = false;
                }
                x42Var.I = z;
                if (!z && x42Var.G != null) {
                    x42Var.G = null;
                }
                if (i == 0) {
                    int M = gl.M(13.0f);
                    s12 s12Var = x42Var.b;
                    int i2 = s12Var.t0;
                    if (((s12Var.Y3[0] - i2) - M) + i2 < a.getCurrentActionBarHeight() && (v89Var = (v89) fuVar.L(0)) != null) {
                        View view = v89Var.a;
                        if (view.getTop() > 0) {
                            fuVar.z0(0, view.getTop(), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                if (i == 1 && x42Var.d0 && x42Var.e0) {
                    gl.u1(x42Var.b.getCurrentFocus());
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 0:
                x42 x42Var = this.b;
                x42Var.g0();
                if (x42Var.G != null) {
                    x42Var.H += i2;
                }
                x42Var.b.I1(x42Var, i2);
                return;
            default:
                return;
        }
    }
}
