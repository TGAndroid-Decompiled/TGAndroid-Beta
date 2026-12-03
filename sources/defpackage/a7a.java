package defpackage;

import android.os.Build;
public final class a7a implements a25, z15 {
    public final b7a a;

    public a7a(b7a b7aVar) {
        this.a = b7aVar;
    }

    @Override
    public final int g() {
        return wtb.v0(wtb.d6, this.a.H0);
    }

    @Override
    public final void o(int i) {
        b7a b7aVar = this.a;
        us3 us3Var = b7aVar.c2;
        if (Build.VERSION.SDK_INT >= 31 && us3Var != null) {
            if (a0e.a(i, 4)) {
                us3Var.h(b7aVar.V0.e());
            }
            us3Var.e(b7aVar.e2, b7aVar.b.getWidth(), b7aVar.b.getHeight());
        }
    }
}
