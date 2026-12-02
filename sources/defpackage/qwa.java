package defpackage;

import android.os.Build;
public final class qwa implements a25, b25 {
    public final ywa a;

    @Override
    public final int g() {
        return this.a.T0();
    }

    @Override
    public final void o(int i) {
        ywa ywaVar = this.a;
        us3 us3Var = ywaVar.i2;
        if (Build.VERSION.SDK_INT >= 31 && us3Var != null) {
            if (b0e.a(i, 4)) {
                us3Var.h(ywaVar.V0.e());
            }
            us3Var.e(ywaVar.n2, ywaVar.b.getWidth(), ywaVar.b.getHeight());
        }
    }
}
