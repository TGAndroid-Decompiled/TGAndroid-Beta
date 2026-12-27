package defpackage;

import android.view.View;
import android.view.WindowInsets;
public final class c33 implements jz4, s78 {
    public final h33 a;

    public c33(h33 h33Var) {
        this.a = h33Var;
    }

    @Override
    public final w9f D1(View view, w9f w9fVar) {
        boolean z;
        WindowInsets g = w9fVar.g();
        h33 h33Var = this.a;
        h33Var.n0(g);
        bp0 bp0Var = h33Var.S1;
        if (w9fVar.a.f(8).d > 0) {
            z = true;
        } else {
            z = false;
        }
        bp0Var.a(z, true);
        return w9f.b;
    }

    @Override
    public final void a(int i) {
        int min = Math.min(i, an.M(144.0f));
        if (i > 0) {
            min -= an.M(8.0f);
        }
        h33 h33Var = this.a;
        if (h33Var.f2 != min) {
            h33Var.f2 = min;
            h33Var.R1.a(min);
            h33Var.b2.postOnAnimation(new xc2(h33Var, (byte) 22));
        }
    }
}
