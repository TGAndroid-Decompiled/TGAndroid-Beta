package defpackage;

import android.view.View;
import android.view.WindowInsets;
public final class q03 implements au4, ty7 {
    public final v03 a;

    public q03(v03 v03Var) {
        this.a = v03Var;
    }

    @Override
    public final kbd F0(View view, kbd kbdVar) {
        boolean z;
        WindowInsets g = kbdVar.g();
        v03 v03Var = this.a;
        v03Var.m0(g);
        on0 on0Var = v03Var.P1;
        if (kbdVar.a.f(8).d > 0) {
            z = true;
        } else {
            z = false;
        }
        on0Var.a(z, true);
        return kbd.b;
    }

    @Override
    public final void a(int i) {
        int min = Math.min(i, am.M(144.0f));
        if (i > 0) {
            min -= am.M(8.0f);
        }
        v03 v03Var = this.a;
        if (v03Var.c2 != min) {
            v03Var.c2 = min;
            v03Var.O1.a(min);
            v03Var.Y1.postOnAnimation(new je2(v03Var, (byte) 20));
        }
    }
}
