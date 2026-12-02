package defpackage;

import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowInsets;
public final class tia implements a25, lw7, k8, b25 {
    public final byte a;
    public final zja b;

    public tia(zja zjaVar, byte b) {
        this.a = b;
        this.b = zjaVar;
    }

    @Override
    public final int g() {
        return xtb.v0(xtb.d6, this.b.H0);
    }

    @Override
    public final void j(KeyEvent keyEvent) {
        m8 m8Var;
        m8 m8Var2;
        byte b = this.a;
        zja zjaVar = this.b;
        switch (b) {
            case 2:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = zjaVar.A2) != null && m8Var.isShowing()) {
                    zjaVar.A2.d(true);
                    return;
                }
                return;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var2 = zjaVar.A2) != null && m8Var2.isShowing()) {
                    zjaVar.A2.d(true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void o(int i) {
        zja zjaVar = this.b;
        us3 us3Var = zjaVar.F2;
        if (Build.VERSION.SDK_INT >= 31 && us3Var != null) {
            if (b0e.a(i, 4)) {
                us3Var.h(zjaVar.V0.e());
            }
            us3Var.e(zjaVar.K2, zjaVar.b.getWidth(), zjaVar.b.getHeight());
        }
    }

    @Override
    public final e9d p0(View view, e9d e9dVar) {
        WindowInsets g = e9dVar.g();
        zja zjaVar = this.b;
        zjaVar.m0(g);
        fu5 f = e9dVar.a.f(519);
        if (!zjaVar.x2.equals(f)) {
            zjaVar.x2 = f;
            zjaVar.c.requestLayout();
        }
        return e9d.b;
    }
}
