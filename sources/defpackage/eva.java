package defpackage;

import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowInsets;
public final class eva implements ea5, a78, m8, fa5 {
    public final byte a;
    public final jwa b;

    public eva(jwa jwaVar, byte b) {
        this.a = b;
        this.b = jwaVar;
    }

    @Override
    public final int i() {
        return d7c.u0(d7c.X5, this.b.K0);
    }

    @Override
    public final void l(int i) {
        jwa jwaVar = this.b;
        ox3 ox3Var = jwaVar.I2;
        if (Build.VERSION.SDK_INT >= 31 && ox3Var != null) {
            if (pge.a(i, 4)) {
                ox3Var.h(jwaVar.Y0.e());
            }
            ox3Var.e(jwaVar.N2, jwaVar.b.getWidth(), jwaVar.b.getHeight());
        }
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        o8 o8Var;
        o8 o8Var2;
        byte b = this.a;
        jwa jwaVar = this.b;
        switch (b) {
            case 2:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = jwaVar.D2) != null && o8Var.isShowing()) {
                    jwaVar.D2.d(true);
                    return;
                }
                return;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var2 = jwaVar.D2) != null && o8Var2.isShowing()) {
                    jwaVar.D2.d(true);
                    return;
                }
                return;
        }
    }

    @Override
    public final ipd z1(View view, ipd ipdVar) {
        WindowInsets g = ipdVar.g();
        jwa jwaVar = this.b;
        jwaVar.m0(g);
        x26 f = ipdVar.a.f(519);
        if (!jwaVar.A2.equals(f)) {
            jwaVar.A2 = f;
            jwaVar.c.requestLayout();
        }
        return ipd.b;
    }
}
