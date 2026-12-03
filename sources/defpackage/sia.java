package defpackage;

import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowInsets;
public final class sia implements z15, kw7, k8, a25 {
    public final byte a;
    public final yja b;

    public sia(yja yjaVar, byte b) {
        this.a = b;
        this.b = yjaVar;
    }

    @Override
    public final int g() {
        return wtb.v0(wtb.d6, this.b.H0);
    }

    @Override
    public final void j(KeyEvent keyEvent) {
        m8 m8Var;
        m8 m8Var2;
        byte b = this.a;
        yja yjaVar = this.b;
        switch (b) {
            case 2:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = yjaVar.A2) != null && m8Var.isShowing()) {
                    yjaVar.A2.d(true);
                    return;
                }
                return;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var2 = yjaVar.A2) != null && m8Var2.isShowing()) {
                    yjaVar.A2.d(true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void o(int i) {
        yja yjaVar = this.b;
        us3 us3Var = yjaVar.F2;
        if (Build.VERSION.SDK_INT >= 31 && us3Var != null) {
            if (a0e.a(i, 4)) {
                us3Var.h(yjaVar.V0.e());
            }
            us3Var.e(yjaVar.K2, yjaVar.b.getWidth(), yjaVar.b.getHeight());
        }
    }

    @Override
    public final d9d p0(View view, d9d d9dVar) {
        WindowInsets g = d9dVar.g();
        yja yjaVar = this.b;
        yjaVar.m0(g);
        eu5 f = d9dVar.a.f(519);
        if (!yjaVar.x2.equals(f)) {
            yjaVar.x2 = f;
            yjaVar.c.requestLayout();
        }
        return d9d.b;
    }
}
