package defpackage;

import android.os.Build;
public final class iza implements u35, v35 {
    public final qza a;

    @Override
    public final int g() {
        return this.a.T0();
    }

    @Override
    public final void p(int i) {
        qza qzaVar = this.a;
        et3 et3Var = qzaVar.i2;
        if (Build.VERSION.SDK_INT >= 31 && et3Var != null) {
            if (o2e.a(i, 4)) {
                et3Var.h(qzaVar.V0.e());
            }
            et3Var.e(qzaVar.n2, qzaVar.b.getWidth(), qzaVar.b.getHeight());
        }
    }
}
