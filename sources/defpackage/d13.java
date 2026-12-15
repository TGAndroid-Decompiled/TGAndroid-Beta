package defpackage;

import android.view.View;
import android.view.WindowInsets;
public final class d13 implements qu4, yz7 {
    public final i13 a;

    public d13(i13 i13Var) {
        this.a = i13Var;
    }

    @Override
    public final void a(int i) {
        int min = Math.min(i, bm.M(144.0f));
        if (i > 0) {
            min -= bm.M(8.0f);
        }
        i13 i13Var = this.a;
        if (i13Var.c2 != min) {
            i13Var.c2 = min;
            i13Var.O1.a(min);
            i13Var.Y1.postOnAnimation(new pe2(i13Var, (byte) 20));
        }
    }

    @Override
    public final rdd r1(View view, rdd rddVar) {
        boolean z;
        WindowInsets g = rddVar.g();
        i13 i13Var = this.a;
        i13Var.m0(g);
        on0 on0Var = i13Var.P1;
        if (rddVar.a.f(8).d > 0) {
            z = true;
        } else {
            z = false;
        }
        on0Var.a(z, true);
        return rdd.b;
    }
}
