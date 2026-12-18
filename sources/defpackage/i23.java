package defpackage;

import android.view.View;
import android.view.WindowInsets;
public final class i23 implements ly4, i68 {
    public final n23 a;

    public i23(n23 n23Var) {
        this.a = n23Var;
    }

    @Override
    public final cod J0(View view, cod codVar) {
        boolean z;
        WindowInsets g = codVar.g();
        n23 n23Var = this.a;
        n23Var.l0(g);
        fo0 fo0Var = n23Var.S1;
        if (codVar.a.f(8).d > 0) {
            z = true;
        } else {
            z = false;
        }
        fo0Var.a(z, true);
        return cod.b;
    }

    @Override
    public final void a(int i) {
        int min = Math.min(i, cm.M(144.0f));
        if (i > 0) {
            min -= cm.M(8.0f);
        }
        n23 n23Var = this.a;
        if (n23Var.f2 != min) {
            n23Var.f2 = min;
            n23Var.R1.a(min);
            n23Var.b2.postOnAnimation(new og2(n23Var, (byte) 19));
        }
    }
}
