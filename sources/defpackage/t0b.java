package defpackage;

import android.os.Build;
public final class t0b implements z55, a65 {
    public final a1b a;

    @Override
    public final int k() {
        return this.a.U0();
    }

    @Override
    public final void l(int i) {
        a1b a1bVar = this.a;
        ju3 ju3Var = a1bVar.l2;
        if (Build.VERSION.SDK_INT >= 31 && ju3Var != null) {
            if (uvg.a(i, 4)) {
                ju3Var.h(a1bVar.Y0.e());
            }
            ju3Var.e(a1bVar.q2, a1bVar.b.getWidth(), a1bVar.b.getHeight());
        }
    }
}
