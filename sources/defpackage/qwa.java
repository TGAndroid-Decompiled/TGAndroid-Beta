package defpackage;

import android.os.Build;
public final class qwa implements b25, c25 {
    public final ywa a;

    @Override
    public final int g() {
        return this.a.T0();
    }

    @Override
    public final void o(int i) {
        ywa ywaVar = this.a;
        vs3 vs3Var = ywaVar.i2;
        if (Build.VERSION.SDK_INT >= 31 && vs3Var != null) {
            if (a0e.a(i, 4)) {
                vs3Var.h(ywaVar.V0.e());
            }
            vs3Var.e(ywaVar.n2, ywaVar.b.getWidth(), ywaVar.b.getHeight());
        }
    }
}
