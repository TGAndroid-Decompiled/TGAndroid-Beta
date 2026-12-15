package defpackage;

import android.os.Build;
public final class qaa implements j45, i45 {
    public final raa a;

    public qaa(raa raaVar) {
        this.a = raaVar;
    }

    @Override
    public final int h() {
        return eyb.u0(eyb.X5, this.a.H0);
    }

    @Override
    public final void q(int i) {
        raa raaVar = this.a;
        tt3 tt3Var = raaVar.c2;
        if (Build.VERSION.SDK_INT >= 31 && tt3Var != null) {
            if (l4e.a(i, 4)) {
                tt3Var.h(raaVar.V0.e());
            }
            tt3Var.e(raaVar.e2, raaVar.b.getWidth(), raaVar.b.getHeight());
        }
    }
}
