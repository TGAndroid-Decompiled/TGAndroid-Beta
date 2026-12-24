package defpackage;

import android.view.View;
import android.view.WindowInsets;
public final class a13 implements pu4, l18 {
    public final f13 a;

    public a13(f13 f13Var) {
        this.a = f13Var;
    }

    @Override
    public final bhd N1(View view, bhd bhdVar) {
        boolean z;
        WindowInsets g = bhdVar.g();
        f13 f13Var = this.a;
        f13Var.m0(g);
        mn0 mn0Var = f13Var.P1;
        if (bhdVar.a.f(8).d > 0) {
            z = true;
        } else {
            z = false;
        }
        mn0Var.a(z, true);
        return bhd.b;
    }

    @Override
    public final void a(int i) {
        int min = Math.min(i, bm.M(144.0f));
        if (i > 0) {
            min -= bm.M(8.0f);
        }
        f13 f13Var = this.a;
        if (f13Var.c2 != min) {
            f13Var.c2 = min;
            f13Var.O1.a(min);
            f13Var.Y1.postOnAnimation(new pe2(f13Var, (byte) 20));
        }
    }
}
