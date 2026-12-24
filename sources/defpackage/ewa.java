package defpackage;

import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowInsets;
public final class ewa implements ga5, x78, m8, ha5 {
    public final byte a;
    public final jxa b;

    public ewa(jxa jxaVar, byte b) {
        this.a = b;
        this.b = jxaVar;
    }

    @Override
    public final rqd A1(View view, rqd rqdVar) {
        WindowInsets g = rqdVar.g();
        jxa jxaVar = this.b;
        jxaVar.m0(g);
        b36 f = rqdVar.a.f(519);
        if (!jxaVar.A2.equals(f)) {
            jxaVar.A2 = f;
            jxaVar.c.requestLayout();
        }
        return rqd.b;
    }

    @Override
    public final int i() {
        return l8c.u0(l8c.X5, this.b.K0);
    }

    @Override
    public final void l(int i) {
        jxa jxaVar = this.b;
        qx3 qx3Var = jxaVar.I2;
        if (Build.VERSION.SDK_INT >= 31 && qx3Var != null) {
            if (the.a(i, 4)) {
                qx3Var.h(jxaVar.Y0.e());
            }
            qx3Var.e(jxaVar.N2, jxaVar.b.getWidth(), jxaVar.b.getHeight());
        }
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        o8 o8Var;
        o8 o8Var2;
        byte b = this.a;
        jxa jxaVar = this.b;
        switch (b) {
            case 2:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = jxaVar.D2) != null && o8Var.isShowing()) {
                    jxaVar.D2.d(true);
                    return;
                }
                return;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var2 = jxaVar.D2) != null && o8Var2.isShowing()) {
                    jxaVar.D2.d(true);
                    return;
                }
                return;
        }
    }
}
