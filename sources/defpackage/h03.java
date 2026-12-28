package defpackage;

import android.view.View;
import android.view.WindowInsets;
public final class h03 implements jv4, c08 {
    public final m03 a;

    public h03(m03 m03Var) {
        this.a = m03Var;
    }

    @Override
    public final void a(int i) {
        int min = Math.min(i, nm.M(144.0f));
        if (i > 0) {
            min -= nm.M(8.0f);
        }
        m03 m03Var = this.a;
        if (m03Var.f2 != min) {
            m03Var.f2 = min;
            m03Var.R1.a(min);
            m03Var.b2.postOnAnimation(new va2(m03Var, (byte) 22));
        }
    }

    @Override
    public final g0g q1(View view, g0g g0gVar) {
        boolean z;
        WindowInsets g = g0gVar.g();
        m03 m03Var = this.a;
        m03Var.n0(g);
        fo0 fo0Var = m03Var.S1;
        if (g0gVar.a.f(8).d > 0) {
            z = true;
        } else {
            z = false;
        }
        fo0Var.a(z, true);
        return g0g.b;
    }
}
