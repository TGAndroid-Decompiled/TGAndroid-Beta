package defpackage;

import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowInsets;
public final class lka implements p25, by7, m8, q25 {
    public final byte a;
    public final qla b;

    public lka(qla qlaVar, byte b) {
        this.a = b;
        this.b = qlaVar;
    }

    @Override
    public final int i() {
        return svb.w0(svb.d6, this.b.H0);
    }

    @Override
    public final void j(int i) {
        qla qlaVar = this.b;
        at3 at3Var = qlaVar.F2;
        if (Build.VERSION.SDK_INT >= 31 && at3Var != null) {
            if (v1e.a(i, 4)) {
                at3Var.h(qlaVar.V0.e());
            }
            at3Var.e(qlaVar.K2, qlaVar.b.getWidth(), qlaVar.b.getHeight());
        }
    }

    @Override
    public final void l(KeyEvent keyEvent) {
        o8 o8Var;
        o8 o8Var2;
        byte b = this.a;
        qla qlaVar = this.b;
        switch (b) {
            case 2:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = qlaVar.A2) != null && o8Var.isShowing()) {
                    qlaVar.A2.d(true);
                    return;
                }
                return;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var2 = qlaVar.A2) != null && o8Var2.isShowing()) {
                    qlaVar.A2.d(true);
                    return;
                }
                return;
        }
    }

    @Override
    public final zad w0(View view, zad zadVar) {
        WindowInsets g = zadVar.g();
        qla qlaVar = this.b;
        qlaVar.m0(g);
        uu5 f = zadVar.a.f(519);
        if (!qlaVar.x2.equals(f)) {
            qlaVar.x2 = f;
            qlaVar.c.requestLayout();
        }
        return zad.b;
    }
}
