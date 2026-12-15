package defpackage;

import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowInsets;
public final class qma implements k45, yz7, m8, l45 {
    public final byte a;
    public final wna b;

    public qma(wna wnaVar, byte b) {
        this.a = b;
        this.b = wnaVar;
    }

    @Override
    public final int h() {
        return gyb.u0(gyb.X5, this.b.H0);
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        o8 o8Var;
        o8 o8Var2;
        byte b = this.a;
        wna wnaVar = this.b;
        switch (b) {
            case 2:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = wnaVar.A2) != null && o8Var.isShowing()) {
                    wnaVar.A2.d(true);
                    return;
                }
                return;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var2 = wnaVar.A2) != null && o8Var2.isShowing()) {
                    wnaVar.A2.d(true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void q(int i) {
        wna wnaVar = this.b;
        tt3 tt3Var = wnaVar.F2;
        if (Build.VERSION.SDK_INT >= 31 && tt3Var != null) {
            if (n4e.a(i, 4)) {
                tt3Var.h(wnaVar.V0.e());
            }
            tt3Var.e(wnaVar.K2, wnaVar.b.getWidth(), wnaVar.b.getHeight());
        }
    }

    @Override
    public final rdd r1(View view, rdd rddVar) {
        WindowInsets g = rddVar.g();
        wna wnaVar = this.b;
        wnaVar.m0(g);
        xw5 f = rddVar.a.f(519);
        if (!wnaVar.x2.equals(f)) {
            wnaVar.x2 = f;
            wnaVar.c.requestLayout();
        }
        return rdd.b;
    }
}
