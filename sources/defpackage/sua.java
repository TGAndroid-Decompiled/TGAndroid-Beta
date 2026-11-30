package defpackage;

import android.os.Build;
public final class sua implements j05, k05 {
    public final ava a;

    @Override
    public final int g() {
        return this.a.Z0();
    }

    @Override
    public final void j(int i) {
        ava avaVar = this.a;
        gr3 gr3Var = avaVar.m2;
        if (Build.VERSION.SDK_INT >= 31 && gr3Var != null) {
            if (uxd.a(i, 4)) {
                gr3Var.h(avaVar.X0.e());
            }
            gr3Var.e(avaVar.r2, avaVar.b.getWidth(), avaVar.b.getHeight());
        }
    }
}
