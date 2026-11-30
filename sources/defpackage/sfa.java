package defpackage;

import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowInsets;
public final class sfa implements oz4, it7, k8, pz4 {
    public final byte a;
    public final xga b;

    public sfa(xga xgaVar, byte b) {
        this.a = b;
        this.b = xgaVar;
    }

    @Override
    public final i5d S(View view, i5d i5dVar) {
        WindowInsets g = i5dVar.g();
        xga xgaVar = this.b;
        xgaVar.q0(g);
        lr5 f = i5dVar.a.f(519);
        if (!xgaVar.B2.equals(f)) {
            xgaVar.B2 = f;
            xgaVar.c.requestLayout();
        }
        return i5d.b;
    }

    @Override
    public final int h() {
        return pqb.v0(pqb.d6, this.b.J0);
    }

    @Override
    public final void o(KeyEvent keyEvent) {
        m8 m8Var;
        m8 m8Var2;
        byte b = this.a;
        xga xgaVar = this.b;
        switch (b) {
            case 2:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = xgaVar.E2) != null && m8Var.isShowing()) {
                    xgaVar.E2.d(true);
                    return;
                }
                return;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var2 = xgaVar.E2) != null && m8Var2.isShowing()) {
                    xgaVar.E2.d(true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void q(int i) {
        xga xgaVar = this.b;
        dr3 dr3Var = xgaVar.J2;
        if (Build.VERSION.SDK_INT >= 31 && dr3Var != null) {
            if (svd.a(i, 4)) {
                dr3Var.h(xgaVar.X0.e());
            }
            dr3Var.e(xgaVar.O2, xgaVar.b.getWidth(), xgaVar.b.getHeight());
        }
    }
}
