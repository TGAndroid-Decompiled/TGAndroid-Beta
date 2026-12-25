package defpackage;

import android.os.Build;
public final class bja implements fa5, ea5 {
    public final cja a;

    public bja(cja cjaVar) {
        this.a = cjaVar;
    }

    @Override
    public final int i() {
        return d7c.u0(d7c.X5, this.a.K0);
    }

    @Override
    public final void l(int i) {
        cja cjaVar = this.a;
        ox3 ox3Var = cjaVar.f2;
        if (Build.VERSION.SDK_INT >= 31 && ox3Var != null) {
            if (pge.a(i, 4)) {
                ox3Var.h(cjaVar.Y0.e());
            }
            ox3Var.e(cjaVar.h2, cjaVar.b.getWidth(), cjaVar.b.getHeight());
        }
    }
}
