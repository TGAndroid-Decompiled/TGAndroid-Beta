package defpackage;

import android.os.Build;
public final class b7a implements c25, b25 {
    public final c7a a;

    public b7a(c7a c7aVar) {
        this.a = c7aVar;
    }

    @Override
    public final int g() {
        return wtb.v0(wtb.d6, this.a.H0);
    }

    @Override
    public final void o(int i) {
        c7a c7aVar = this.a;
        vs3 vs3Var = c7aVar.c2;
        if (Build.VERSION.SDK_INT >= 31 && vs3Var != null) {
            if (a0e.a(i, 4)) {
                vs3Var.h(c7aVar.V0.e());
            }
            vs3Var.e(c7aVar.e2, c7aVar.b.getWidth(), c7aVar.b.getHeight());
        }
    }
}
