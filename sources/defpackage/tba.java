package defpackage;

import android.os.Build;
public final class tba implements a65, z55 {
    public final uba a;

    public tba(uba ubaVar) {
        this.a = ubaVar;
    }

    @Override
    public final int k() {
        return yle.u0(yle.X5, this.a.K0);
    }

    @Override
    public final void l(int i) {
        uba ubaVar = this.a;
        ju3 ju3Var = ubaVar.f2;
        if (Build.VERSION.SDK_INT >= 31 && ju3Var != null) {
            if (uvg.a(i, 4)) {
                ju3Var.h(ubaVar.Y0.e());
            }
            ju3Var.e(ubaVar.h2, ubaVar.b.getWidth(), ubaVar.b.getHeight());
        }
    }
}
