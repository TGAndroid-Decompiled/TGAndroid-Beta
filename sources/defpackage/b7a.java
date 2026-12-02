package defpackage;

import android.os.Build;
public final class b7a implements b25, a25 {
    public final c7a a;

    public b7a(c7a c7aVar) {
        this.a = c7aVar;
    }

    @Override
    public final int g() {
        return xtb.v0(xtb.d6, this.a.H0);
    }

    @Override
    public final void o(int i) {
        c7a c7aVar = this.a;
        us3 us3Var = c7aVar.c2;
        if (Build.VERSION.SDK_INT >= 31 && us3Var != null) {
            if (b0e.a(i, 4)) {
                us3Var.h(c7aVar.V0.e());
            }
            us3Var.e(c7aVar.e2, c7aVar.b.getWidth(), c7aVar.b.getHeight());
        }
    }
}
