package defpackage;

import android.view.View;
import android.view.WindowInsets;
public final class k03 implements lt4, lw7 {
    public final p03 a;

    public k03(p03 p03Var) {
        this.a = p03Var;
    }

    @Override
    public final void a(int i) {
        int min = Math.min(i, pl.M(144.0f));
        if (i > 0) {
            min -= pl.M(8.0f);
        }
        p03 p03Var = this.a;
        if (p03Var.c2 != min) {
            p03Var.c2 = min;
            p03Var.O1.a(min);
            p03Var.Y1.postOnAnimation(new ce2(p03Var, (byte) 20));
        }
    }

    @Override
    public final d9d p0(View view, d9d d9dVar) {
        boolean z;
        WindowInsets g = d9dVar.g();
        p03 p03Var = this.a;
        p03Var.m0(g);
        dn0 dn0Var = p03Var.P1;
        if (d9dVar.a.f(8).d > 0) {
            z = true;
        } else {
            z = false;
        }
        dn0Var.a(z, true);
        return d9d.b;
    }
}
