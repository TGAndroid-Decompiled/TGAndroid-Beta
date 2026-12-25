package defpackage;

import android.view.View;
import android.view.WindowInsets;
public final class i33 implements nz4, a78 {
    public final n33 a;

    public i33(n33 n33Var) {
        this.a = n33Var;
    }

    @Override
    public final void c(int i) {
        int min = Math.min(i, cn.M(144.0f));
        if (i > 0) {
            min -= cn.M(8.0f);
        }
        n33 n33Var = this.a;
        if (n33Var.f2 != min) {
            n33Var.f2 = min;
            n33Var.R1.a(min);
            n33Var.b2.postOnAnimation(new dd2(n33Var, (byte) 22));
        }
    }

    @Override
    public final ipd z1(View view, ipd ipdVar) {
        boolean z;
        WindowInsets g = ipdVar.g();
        n33 n33Var = this.a;
        n33Var.m0(g);
        ep0 ep0Var = n33Var.S1;
        if (ipdVar.a.f(8).d > 0) {
            z = true;
        } else {
            z = false;
        }
        ep0Var.a(z, true);
        return ipd.b;
    }
}
