package defpackage;

import android.view.View;
import android.view.WindowInsets;
public final class o03 implements xt4, by7 {
    public final t03 a;

    public o03(t03 t03Var) {
        this.a = t03Var;
    }

    @Override
    public final void a(int i) {
        int min = Math.min(i, ul.M(144.0f));
        if (i > 0) {
            min -= ul.M(8.0f);
        }
        t03 t03Var = this.a;
        if (t03Var.c2 != min) {
            t03Var.c2 = min;
            t03Var.O1.a(min);
            t03Var.Y1.postOnAnimation(new ge2(t03Var, (byte) 20));
        }
    }

    @Override
    public final zad w0(View view, zad zadVar) {
        boolean z;
        WindowInsets g = zadVar.g();
        t03 t03Var = this.a;
        t03Var.m0(g);
        in0 in0Var = t03Var.P1;
        if (zadVar.a.f(8).d > 0) {
            z = true;
        } else {
            z = false;
        }
        in0Var.a(z, true);
        return zad.b;
    }
}
