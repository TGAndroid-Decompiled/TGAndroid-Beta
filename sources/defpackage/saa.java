package defpackage;

import android.os.Build;
public final class saa implements l45, k45 {
    public final taa a;

    public saa(taa taaVar) {
        this.a = taaVar;
    }

    @Override
    public final int h() {
        return gyb.u0(gyb.X5, this.a.H0);
    }

    @Override
    public final void q(int i) {
        taa taaVar = this.a;
        tt3 tt3Var = taaVar.c2;
        if (Build.VERSION.SDK_INT >= 31 && tt3Var != null) {
            if (n4e.a(i, 4)) {
                tt3Var.h(taaVar.V0.e());
            }
            tt3Var.e(taaVar.e2, taaVar.b.getWidth(), taaVar.b.getHeight());
        }
    }
}
