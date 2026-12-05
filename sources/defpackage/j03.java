package defpackage;

import android.view.View;
import android.view.WindowInsets;
public final class j03 implements tt4, ux7 {
    public final o03 a;

    public j03(o03 o03Var) {
        this.a = o03Var;
    }

    @Override
    public final tad A0(View view, tad tadVar) {
        boolean z;
        WindowInsets g = tadVar.g();
        o03 o03Var = this.a;
        o03Var.m0(g);
        dn0 dn0Var = o03Var.P1;
        if (tadVar.a.f(8).d > 0) {
            z = true;
        } else {
            z = false;
        }
        dn0Var.a(z, true);
        return tad.b;
    }

    @Override
    public final void a(int i) {
        int min = Math.min(i, pl.M(144.0f));
        if (i > 0) {
            min -= pl.M(8.0f);
        }
        o03 o03Var = this.a;
        if (o03Var.c2 != min) {
            o03Var.c2 = min;
            o03Var.O1.a(min);
            o03Var.Y1.postOnAnimation(new be2(o03Var, (byte) 20));
        }
    }
}
