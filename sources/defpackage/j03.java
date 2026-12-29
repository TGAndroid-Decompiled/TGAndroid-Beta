package defpackage;

import android.view.View;
import android.view.WindowInsets;
public final class j03 implements kv4, t18 {
    public final o03 a;

    public j03(o03 o03Var) {
        this.a = o03Var;
    }

    @Override
    public final void a(int i) {
        int min = Math.min(i, nm.M(144.0f));
        if (i > 0) {
            min -= nm.M(8.0f);
        }
        o03 o03Var = this.a;
        if (o03Var.f2 != min) {
            o03Var.f2 = min;
            o03Var.R1.a(min);
            o03Var.b2.postOnAnimation(new wa2(o03Var, (byte) 22));
        }
    }

    @Override
    public final b4g w1(View view, b4g b4gVar) {
        boolean z;
        WindowInsets g = b4gVar.g();
        o03 o03Var = this.a;
        o03Var.n0(g);
        fo0 fo0Var = o03Var.S1;
        if (b4gVar.a.f(8).d > 0) {
            z = true;
        } else {
            z = false;
        }
        fo0Var.a(z, true);
        return b4g.b;
    }
}
