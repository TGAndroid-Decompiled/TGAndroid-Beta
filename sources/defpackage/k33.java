package defpackage;

import android.view.View;
import android.view.WindowInsets;
public final class k33 implements pz4, x78 {
    public final p33 a;

    public k33(p33 p33Var) {
        this.a = p33Var;
    }

    @Override
    public final rqd A1(View view, rqd rqdVar) {
        boolean z;
        WindowInsets g = rqdVar.g();
        p33 p33Var = this.a;
        p33Var.m0(g);
        fp0 fp0Var = p33Var.S1;
        if (rqdVar.a.f(8).d > 0) {
            z = true;
        } else {
            z = false;
        }
        fp0Var.a(z, true);
        return rqd.b;
    }

    @Override
    public final void a(int i) {
        int min = Math.min(i, cn.M(144.0f));
        if (i > 0) {
            min -= cn.M(8.0f);
        }
        p33 p33Var = this.a;
        if (p33Var.f2 != min) {
            p33Var.f2 = min;
            p33Var.R1.a(min);
            p33Var.b2.postOnAnimation(new mg2(p33Var, (byte) 21));
        }
    }
}
