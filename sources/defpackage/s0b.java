package defpackage;

import android.os.Build;
public final class s0b implements k45, l45 {
    public final a1b a;

    @Override
    public final int h() {
        return this.a.T0();
    }

    @Override
    public final void q(int i) {
        a1b a1bVar = this.a;
        tt3 tt3Var = a1bVar.i2;
        if (Build.VERSION.SDK_INT >= 31 && tt3Var != null) {
            if (n4e.a(i, 4)) {
                tt3Var.h(a1bVar.V0.e());
            }
            tt3Var.e(a1bVar.n2, a1bVar.b.getWidth(), a1bVar.b.getHeight());
        }
    }
}
