package defpackage;

import android.os.Build;
public final class bka implements ha5, ga5 {
    public final cka a;

    public bka(cka ckaVar) {
        this.a = ckaVar;
    }

    @Override
    public final int i() {
        return l8c.u0(l8c.X5, this.a.K0);
    }

    @Override
    public final void l(int i) {
        cka ckaVar = this.a;
        qx3 qx3Var = ckaVar.f2;
        if (Build.VERSION.SDK_INT >= 31 && qx3Var != null) {
            if (the.a(i, 4)) {
                qx3Var.h(ckaVar.Y0.e());
            }
            qx3Var.e(ckaVar.h2, ckaVar.b.getWidth(), ckaVar.b.getHeight());
        }
    }
}
