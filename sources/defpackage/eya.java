package defpackage;

import android.os.Build;
public final class eya implements j25, k25 {
    public final mya a;

    @Override
    public final int g() {
        return this.a.T0();
    }

    @Override
    public final void o(int i) {
        mya myaVar = this.a;
        ws3 ws3Var = myaVar.i2;
        if (Build.VERSION.SDK_INT >= 31 && ws3Var != null) {
            if (q1e.a(i, 4)) {
                ws3Var.h(myaVar.V0.e());
            }
            ws3Var.e(myaVar.n2, myaVar.b.getWidth(), myaVar.b.getHeight());
        }
    }
}
