package defpackage;

import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowInsets;
public final class tia implements b25, lw7, k8, c25 {
    public final byte a;
    public final zja b;

    public tia(zja zjaVar, byte b) {
        this.a = b;
        this.b = zjaVar;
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
        vs3 vs3Var = zjaVar.F2;
        if (Build.VERSION.SDK_INT >= 31 && vs3Var != null) {
            if (a0e.a(i, 4)) {
                vs3Var.h(zjaVar.V0.e());
            }
            vs3Var.e(zjaVar.K2, zjaVar.b.getWidth(), zjaVar.b.getHeight());
        }
    }

    @Override
    public final d9d p0(View view, d9d d9dVar) {
        WindowInsets g = d9dVar.g();
        zja zjaVar = this.b;
        zjaVar.m0(g);
        gu5 f = d9dVar.a.f(519);
        if (!zjaVar.x2.equals(f)) {
            zjaVar.x2 = f;
            zjaVar.c.requestLayout();
        }
        return d9d.b;
    }
}
