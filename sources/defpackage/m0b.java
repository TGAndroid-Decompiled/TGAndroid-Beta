package defpackage;

import android.os.Build;
public final class m0b implements f45, g45 {
    public final u0b a;

    @Override
    public final int h() {
        return this.a.T0();
    }

    @Override
    public final void q(int i) {
        u0b u0bVar = this.a;
        qt3 qt3Var = u0bVar.i2;
        if (Build.VERSION.SDK_INT >= 31 && qt3Var != null) {
            if (z3e.a(i, 4)) {
                qt3Var.h(u0bVar.V0.e());
            }
            qt3Var.e(u0bVar.n2, u0bVar.b.getWidth(), u0bVar.b.getHeight());
        }
    }
}
