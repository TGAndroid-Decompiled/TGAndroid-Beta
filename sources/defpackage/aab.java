package defpackage;

import android.os.Build;
public final class aab implements aa5, ba5 {
    public final iab a;

    @Override
    public final int c() {
        return this.a.U0();
    }

    @Override
    public final void r(int i) {
        iab iabVar = this.a;
        kx3 kx3Var = iabVar.l2;
        if (Build.VERSION.SDK_INT >= 31 && kx3Var != null) {
            if (e1g.a(i, 4)) {
                kx3Var.h(iabVar.Y0.e());
            }
            kx3Var.e(iabVar.q2, iabVar.b.getWidth(), iabVar.b.getHeight());
        }
    }
}
