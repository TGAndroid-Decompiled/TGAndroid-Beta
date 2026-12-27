package defpackage;

import android.os.Build;
public final class uja implements ba5, aa5 {
    public final vja a;

    public uja(vja vjaVar) {
        this.a = vjaVar;
    }

    @Override
    public final int c() {
        return ord.u0(ord.X5, this.a.K0);
    }

    @Override
    public final void r(int i) {
        vja vjaVar = this.a;
        kx3 kx3Var = vjaVar.f2;
        if (Build.VERSION.SDK_INT >= 31 && kx3Var != null) {
            if (e1g.a(i, 4)) {
                kx3Var.h(vjaVar.Y0.e());
            }
            kx3Var.e(vjaVar.h2, vjaVar.b.getWidth(), vjaVar.b.getHeight());
        }
    }
}
