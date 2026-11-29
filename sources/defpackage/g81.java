package defpackage;

import android.view.View;
public final class g81 implements i99 {
    public final u99 a;
    public final h81 b;

    public g81(h81 h81Var, u99 u99Var) {
        this.b = h81Var;
        this.a = u99Var;
    }

    @Override
    public final void d(int i, View view) {
        x81 x81Var = this.b.f;
        u99 u99Var = this.a;
        i81 i81Var = (i81) u99Var.getAdapter();
        q81 q81Var = (q81) i81Var.e.get(i);
        if (view instanceof dma) {
            int i2 = x81.H;
            x81Var.c(q81Var, (s81) i81Var, u99Var);
            return;
        }
        m81 m81Var = x81Var.G;
        if (m81Var != null) {
            m81Var.g(q81Var.c, q81Var.d, false);
        }
    }
}
