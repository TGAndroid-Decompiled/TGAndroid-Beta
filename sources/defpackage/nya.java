package defpackage;

import android.os.Build;
public final class nya implements p25, q25 {
    public final vya a;

    @Override
    public final int i() {
        return this.a.T0();
    }

    @Override
    public final void j(int i) {
        vya vyaVar = this.a;
        at3 at3Var = vyaVar.i2;
        if (Build.VERSION.SDK_INT >= 31 && at3Var != null) {
            if (v1e.a(i, 4)) {
                at3Var.h(vyaVar.V0.e());
            }
            at3Var.e(vyaVar.n2, vyaVar.b.getWidth(), vyaVar.b.getHeight());
        }
    }
}
