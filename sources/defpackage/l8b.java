package defpackage;

import android.os.Build;
public final class l8b implements x85, y85 {
    public final t8b a;

    @Override
    public final int h() {
        return this.a.T0();
    }

    @Override
    public final void r(int i) {
        t8b t8bVar = this.a;
        jw3 jw3Var = t8bVar.l2;
        if (Build.VERSION.SDK_INT >= 31 && jw3Var != null) {
            if (dfe.a(i, 4)) {
                jw3Var.h(t8bVar.Y0.e());
            }
            jw3Var.e(t8bVar.q2, t8bVar.b.getWidth(), t8bVar.b.getHeight());
        }
    }
}
