package defpackage;

import android.os.Build;
public final class hab implements ga5, ha5 {
    public final pab a;

    @Override
    public final int i() {
        return this.a.U0();
    }

    @Override
    public final void l(int i) {
        pab pabVar = this.a;
        qx3 qx3Var = pabVar.l2;
        if (Build.VERSION.SDK_INT >= 31 && qx3Var != null) {
            if (the.a(i, 4)) {
                qx3Var.h(pabVar.Y0.e());
            }
            qx3Var.e(pabVar.q2, pabVar.b.getWidth(), pabVar.b.getHeight());
        }
    }
}
