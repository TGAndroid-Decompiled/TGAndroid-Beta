package defpackage;

import android.view.View;
import android.view.WindowInsets;
public final class t03 implements cu4, gz7 {
    public final y03 a;

    public t03(y03 y03Var) {
        this.a = y03Var;
    }

    @Override
    public final void a(int i) {
        int min = Math.min(i, bm.M(144.0f));
        if (i > 0) {
            min -= bm.M(8.0f);
        }
        y03 y03Var = this.a;
        if (y03Var.c2 != min) {
            y03Var.c2 = min;
            y03Var.O1.a(min);
            y03Var.Y1.postOnAnimation(new ab2(y03Var, (byte) 22));
        }
    }

    @Override
    public final sbd f0(View view, sbd sbdVar) {
        boolean z;
        WindowInsets g = sbdVar.g();
        y03 y03Var = this.a;
        y03Var.m0(g);
        nn0 nn0Var = y03Var.P1;
        if (sbdVar.a.f(8).d > 0) {
            z = true;
        } else {
            z = false;
        }
        nn0Var.a(z, true);
        return sbd.b;
    }
}
