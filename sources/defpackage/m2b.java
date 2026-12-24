package defpackage;

import android.os.Build;
public final class m2b implements t45, u45 {
    public final u2b a;

    @Override
    public final int i() {
        return this.a.U0();
    }

    @Override
    public final void o(int i) {
        u2b u2bVar = this.a;
        wt3 wt3Var = u2bVar.i2;
        if (Build.VERSION.SDK_INT >= 31 && wt3Var != null) {
            if (q7e.a(i, 4)) {
                wt3Var.h(u2bVar.V0.e());
            }
            wt3Var.e(u2bVar.n2, u2bVar.b.getWidth(), u2bVar.b.getHeight());
        }
    }
}
