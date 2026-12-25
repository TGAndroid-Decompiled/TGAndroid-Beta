package defpackage;

import android.os.Build;
public final class i9b implements ea5, fa5 {
    public final q9b a;

    @Override
    public final int i() {
        return this.a.U0();
    }

    @Override
    public final void l(int i) {
        q9b q9bVar = this.a;
        ox3 ox3Var = q9bVar.l2;
        if (Build.VERSION.SDK_INT >= 31 && ox3Var != null) {
            if (pge.a(i, 4)) {
                ox3Var.h(q9bVar.Y0.e());
            }
            ox3Var.e(q9bVar.q2, q9bVar.b.getWidth(), q9bVar.b.getHeight());
        }
    }
}
