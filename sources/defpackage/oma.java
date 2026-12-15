package defpackage;

import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowInsets;
public final class oma implements i45, wz7, m8, j45 {
    public final byte a;
    public final una b;

    public oma(una unaVar, byte b) {
        this.a = b;
        this.b = unaVar;
    }

    @Override
    public final int h() {
        return eyb.u0(eyb.X5, this.b.H0);
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        o8 o8Var;
        o8 o8Var2;
        byte b = this.a;
        una unaVar = this.b;
        switch (b) {
            case 2:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = unaVar.A2) != null && o8Var.isShowing()) {
                    unaVar.A2.d(true);
                    return;
                }
                return;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var2 = unaVar.A2) != null && o8Var2.isShowing()) {
                    unaVar.A2.d(true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void q(int i) {
        una unaVar = this.b;
        tt3 tt3Var = unaVar.F2;
        if (Build.VERSION.SDK_INT >= 31 && tt3Var != null) {
            if (l4e.a(i, 4)) {
                tt3Var.h(unaVar.V0.e());
            }
            tt3Var.e(unaVar.K2, unaVar.b.getWidth(), unaVar.b.getHeight());
        }
    }

    @Override
    public final pdd r1(View view, pdd pddVar) {
        WindowInsets g = pddVar.g();
        una unaVar = this.b;
        unaVar.m0(g);
        vw5 f = pddVar.a.f(519);
        if (!unaVar.x2.equals(f)) {
            unaVar.x2 = f;
            unaVar.c.requestLayout();
        }
        return pdd.b;
    }
}
