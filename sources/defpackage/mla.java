package defpackage;

import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowInsets;
public final class mla implements y55, c08, k8, z55 {
    public final byte a;
    public final rma b;

    public mla(rma rmaVar, byte b) {
        this.a = b;
        this.b = rmaVar;
    }

    @Override
    public final int k() {
        return aje.u0(aje.X5, this.b.K0);
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        m8 m8Var;
        m8 m8Var2;
        byte b = this.a;
        rma rmaVar = this.b;
        switch (b) {
            case 2:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = rmaVar.D2) != null && m8Var.isShowing()) {
                    rmaVar.D2.d(true);
                    return;
                }
                return;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var2 = rmaVar.D2) != null && m8Var2.isShowing()) {
                    rmaVar.D2.d(true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void q(int i) {
        rma rmaVar = this.b;
        iu3 iu3Var = rmaVar.I2;
        if (Build.VERSION.SDK_INT >= 31 && iu3Var != null) {
            if (esg.a(i, 4)) {
                iu3Var.h(rmaVar.Y0.e());
            }
            iu3Var.e(rmaVar.N2, rmaVar.b.getWidth(), rmaVar.b.getHeight());
        }
    }

    @Override
    public final g0g q1(View view, g0g g0gVar) {
        WindowInsets g = g0gVar.g();
        rma rmaVar = this.b;
        rmaVar.n0(g);
        dx5 f = g0gVar.a.f(519);
        if (!rmaVar.A2.equals(f)) {
            rmaVar.A2 = f;
            rmaVar.c.requestLayout();
        }
        return g0g.b;
    }
}
