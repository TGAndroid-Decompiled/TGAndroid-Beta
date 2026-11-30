package defpackage;

import android.os.Build;
public final class kta implements oz4, pz4 {
    public final sta a;

    @Override
    public final int h() {
        return this.a.Z0();
    }

    @Override
    public final void q(int i) {
        sta staVar = this.a;
        dr3 dr3Var = staVar.m2;
        if (Build.VERSION.SDK_INT >= 31 && dr3Var != null) {
            if (svd.a(i, 4)) {
                dr3Var.h(staVar.X0.e());
            }
            dr3Var.e(staVar.r2, staVar.b.getWidth(), staVar.b.getHeight());
        }
    }
}
