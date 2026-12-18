package defpackage;

import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowInsets;
public final class oua implements x85, i68, m8, y85 {
    public final byte a;
    public final tva b;

    public oua(tva tvaVar, byte b) {
        this.a = b;
        this.b = tvaVar;
    }

    @Override
    public final cod J0(View view, cod codVar) {
        WindowInsets g = codVar.g();
        tva tvaVar = this.b;
        tvaVar.l0(g);
        u16 f = codVar.a.f(519);
        if (!tvaVar.A2.equals(f)) {
            tvaVar.A2 = f;
            tvaVar.c.requestLayout();
        }
        return cod.b;
    }

    @Override
    public final int h() {
        return j6c.u0(j6c.X5, this.b.K0);
    }

    @Override
    public final void o(KeyEvent keyEvent) {
        o8 o8Var;
        o8 o8Var2;
        byte b = this.a;
        tva tvaVar = this.b;
        switch (b) {
            case 2:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = tvaVar.D2) != null && o8Var.isShowing()) {
                    tvaVar.D2.d(true);
                    return;
                }
                return;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var2 = tvaVar.D2) != null && o8Var2.isShowing()) {
                    tvaVar.D2.d(true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void r(int i) {
        tva tvaVar = this.b;
        jw3 jw3Var = tvaVar.I2;
        if (Build.VERSION.SDK_INT >= 31 && jw3Var != null) {
            if (dfe.a(i, 4)) {
                jw3Var.h(tvaVar.Y0.e());
            }
            jw3Var.e(tvaVar.N2, tvaVar.b.getWidth(), tvaVar.b.getHeight());
        }
    }
}
