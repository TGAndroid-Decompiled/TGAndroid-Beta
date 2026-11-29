package defpackage;

import android.view.View;
import android.view.WindowInsets;
public final class sz2 implements ur4, st7 {
    public final xz2 a;

    public sz2(xz2 xz2Var) {
        this.a = xz2Var;
    }

    @Override
    public final t5d R(View view, t5d t5dVar) {
        boolean z;
        WindowInsets g = t5dVar.g();
        xz2 xz2Var = this.a;
        xz2Var.r0(g);
        fn0 fn0Var = xz2Var.T1;
        if (t5dVar.a.f(8).d > 0) {
            z = true;
        } else {
            z = false;
        }
        fn0Var.a(z, true);
        return t5d.b;
    }

    @Override
    public final void a(int i) {
        int min = Math.min(i, hm.L(144.0f));
        if (i > 0) {
            min -= hm.L(8.0f);
        }
        xz2 xz2Var = this.a;
        if (xz2Var.g2 != min) {
            xz2Var.g2 = min;
            xz2Var.S1.a(min);
            xz2Var.c2.postOnAnimation(new rd2(xz2Var, (byte) 20));
        }
    }
}
