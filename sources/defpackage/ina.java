package defpackage;

import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowInsets;
public final class ina implements z55, t18, k8, a65 {
    public final byte a;
    public final noa b;

    public ina(noa noaVar, byte b) {
        this.a = b;
        this.b = noaVar;
    }

    @Override
    public final int k() {
        return yle.u0(yle.X5, this.b.K0);
    }

    @Override
    public final void l(int i) {
        noa noaVar = this.b;
        ju3 ju3Var = noaVar.I2;
        if (Build.VERSION.SDK_INT >= 31 && ju3Var != null) {
            if (uvg.a(i, 4)) {
                ju3Var.h(noaVar.Y0.e());
            }
            ju3Var.e(noaVar.N2, noaVar.b.getWidth(), noaVar.b.getHeight());
        }
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        m8 m8Var;
        m8 m8Var2;
        byte b = this.a;
        noa noaVar = this.b;
        switch (b) {
            case 2:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = noaVar.D2) != null && m8Var.isShowing()) {
                    noaVar.D2.d(true);
                    return;
                }
                return;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var2 = noaVar.D2) != null && m8Var2.isShowing()) {
                    noaVar.D2.d(true);
                    return;
                }
                return;
        }
    }

    @Override
    public final b4g w1(View view, b4g b4gVar) {
        WindowInsets g = b4gVar.g();
        noa noaVar = this.b;
        noaVar.n0(g);
        ex5 f = b4gVar.a.f(519);
        if (!noaVar.A2.equals(f)) {
            noaVar.A2 = f;
            noaVar.c.requestLayout();
        }
        return b4g.b;
    }
}
