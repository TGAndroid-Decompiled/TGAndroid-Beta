package defpackage;

import android.os.Build;
public final class cza implements u35, v35 {
    public final kza a;

    @Override
    public final int f() {
        return this.a.T0();
    }

    @Override
    public final void o(int i) {
        kza kzaVar = this.a;
        ct3 ct3Var = kzaVar.i2;
        if (Build.VERSION.SDK_INT >= 31 && ct3Var != null) {
            if (h2e.a(i, 4)) {
                ct3Var.h(kzaVar.V0.e());
            }
            ct3Var.e(kzaVar.n2, kzaVar.b.getWidth(), kzaVar.b.getHeight());
        }
    }
}
