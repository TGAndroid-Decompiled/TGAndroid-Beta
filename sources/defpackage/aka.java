package defpackage;

import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowInsets;
public final class aka implements j25, ux7, l8, k25 {
    public final byte a;
    public final fla b;

    public aka(fla flaVar, byte b) {
        this.a = b;
        this.b = flaVar;
    }

    @Override
    public final tad A0(View view, tad tadVar) {
        WindowInsets g = tadVar.g();
        fla flaVar = this.b;
        flaVar.m0(g);
        nu5 f = tadVar.a.f(519);
        if (!flaVar.x2.equals(f)) {
            flaVar.x2 = f;
            flaVar.c.requestLayout();
        }
        return tad.b;
    }

    @Override
    public final int g() {
        return lvb.v0(lvb.d6, this.b.H0);
    }

    @Override
    public final void m(KeyEvent keyEvent) {
        n8 n8Var;
        n8 n8Var2;
        byte b = this.a;
        fla flaVar = this.b;
        switch (b) {
            case 2:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (n8Var = flaVar.A2) != null && n8Var.isShowing()) {
                    flaVar.A2.d(true);
                    return;
                }
                return;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (n8Var2 = flaVar.A2) != null && n8Var2.isShowing()) {
                    flaVar.A2.d(true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void o(int i) {
        fla flaVar = this.b;
        ws3 ws3Var = flaVar.F2;
        if (Build.VERSION.SDK_INT >= 31 && ws3Var != null) {
            if (q1e.a(i, 4)) {
                ws3Var.h(flaVar.V0.e());
            }
            ws3Var.e(flaVar.K2, flaVar.b.getWidth(), flaVar.b.getHeight());
        }
    }
}
