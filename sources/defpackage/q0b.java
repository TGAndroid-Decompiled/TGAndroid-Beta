package defpackage;

import android.os.Build;
public final class q0b implements i45, j45 {
    public final y0b a;

    @Override
    public final int h() {
        return this.a.T0();
    }

    @Override
    public final void q(int i) {
        y0b y0bVar = this.a;
        tt3 tt3Var = y0bVar.i2;
        if (Build.VERSION.SDK_INT >= 31 && tt3Var != null) {
            if (l4e.a(i, 4)) {
                tt3Var.h(y0bVar.V0.e());
            }
            tt3Var.e(y0bVar.n2, y0bVar.b.getWidth(), y0bVar.b.getHeight());
        }
    }
}
