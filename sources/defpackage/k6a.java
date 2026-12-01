package defpackage;

import android.os.Build;
public final class k6a implements h15, g15 {
    public final l6a a;

    public k6a(l6a l6aVar) {
        this.a = l6aVar;
    }

    @Override
    public final int g() {
        return ctb.v0(ctb.d6, this.a.H0);
    }

    @Override
    public final void o(int i) {
        l6a l6aVar = this.a;
        bs3 bs3Var = l6aVar.c2;
        if (Build.VERSION.SDK_INT >= 31 && bs3Var != null) {
            if (azd.a(i, 4)) {
                bs3Var.h(l6aVar.V0.e());
            }
            bs3Var.e(l6aVar.e2, l6aVar.b.getWidth(), l6aVar.b.getHeight());
        }
    }
}
