package defpackage;

import android.view.View;
import android.view.WindowInsets;
public final class uy2 implements ws4, lx7 {
    public final zy2 a;

    public uy2(zy2 zy2Var) {
        this.a = zy2Var;
    }

    @Override
    public final qbg V0(View view, qbg qbgVar) {
        boolean z;
        WindowInsets g = qbgVar.g();
        zy2 zy2Var = this.a;
        zy2Var.m0(g);
        zn0 zn0Var = zy2Var.S1;
        if (qbgVar.a.f(8).d > 0) {
            z = true;
        } else {
            z = false;
        }
        zn0Var.a(z, true);
        return qbg.b;
    }

    @Override
    public final void a(int i) {
        int min = Math.min(i, pm.M(144.0f));
        if (i > 0) {
            min -= pm.M(8.0f);
        }
        zy2 zy2Var = this.a;
        if (zy2Var.f2 != min) {
            zy2Var.f2 = min;
            zy2Var.R1.a(min);
            zy2Var.b2.postOnAnimation(new p92(zy2Var, (byte) 22));
        }
    }
}
