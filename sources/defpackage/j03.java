package defpackage;

import android.view.View;
import android.view.WindowInsets;
public final class j03 implements jt4, kw7 {
    public final o03 a;

    public j03(o03 o03Var) {
        this.a = o03Var;
    }

    @Override
    public final void a(int i) {
        int min = Math.min(i, ol.M(144.0f));
        if (i > 0) {
            min -= ol.M(8.0f);
        }
        o03 o03Var = this.a;
        if (o03Var.c2 != min) {
            o03Var.c2 = min;
            o03Var.O1.a(min);
            o03Var.Y1.postOnAnimation(new be2(o03Var, (byte) 20));
        }
    }

    @Override
    public final d9d p0(View view, d9d d9dVar) {
        boolean z;
        WindowInsets g = d9dVar.g();
        o03 o03Var = this.a;
        o03Var.m0(g);
        cn0 cn0Var = o03Var.P1;
        if (d9dVar.a.f(8).d > 0) {
            z = true;
        } else {
            z = false;
        }
        cn0Var.a(z, true);
        return d9d.b;
    }
}
