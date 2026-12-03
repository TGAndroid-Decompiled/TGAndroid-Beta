package defpackage;

import android.os.Build;
public final class pwa implements z15, a25 {
    public final xwa a;

    @Override
    public final int g() {
        return this.a.T0();
    }

    @Override
    public final void o(int i) {
        xwa xwaVar = this.a;
        us3 us3Var = xwaVar.i2;
        if (Build.VERSION.SDK_INT >= 31 && us3Var != null) {
            if (a0e.a(i, 4)) {
                us3Var.h(xwaVar.V0.e());
            }
            us3Var.e(xwaVar.n2, xwaVar.b.getWidth(), xwaVar.b.getHeight());
        }
    }
}
