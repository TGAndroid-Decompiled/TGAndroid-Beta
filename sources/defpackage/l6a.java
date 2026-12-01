package defpackage;

import android.os.Build;
public final class l6a implements g15, f15 {
    public final m6a a;

    public l6a(m6a m6aVar) {
        this.a = m6aVar;
    }

    @Override
    public final int g() {
        return etb.v0(etb.d6, this.a.H0);
    }

    @Override
    public final void o(int i) {
        m6a m6aVar = this.a;
        as3 as3Var = m6aVar.c2;
        if (Build.VERSION.SDK_INT >= 31 && as3Var != null) {
            if (bzd.a(i, 4)) {
                as3Var.h(m6aVar.V0.e());
            }
            as3Var.e(m6aVar.e2, m6aVar.b.getWidth(), m6aVar.b.getHeight());
        }
    }
}
