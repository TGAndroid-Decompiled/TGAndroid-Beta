package defpackage;

import android.os.Build;
public final class maa implements g45, f45 {
    public final naa a;

    public maa(naa naaVar) {
        this.a = naaVar;
    }

    @Override
    public final int h() {
        return vxb.u0(vxb.X5, this.a.H0);
    }

    @Override
    public final void q(int i) {
        naa naaVar = this.a;
        qt3 qt3Var = naaVar.c2;
        if (Build.VERSION.SDK_INT >= 31 && qt3Var != null) {
            if (z3e.a(i, 4)) {
                qt3Var.h(naaVar.V0.e());
            }
            qt3Var.e(naaVar.e2, naaVar.b.getWidth(), naaVar.b.getHeight());
        }
    }
}
