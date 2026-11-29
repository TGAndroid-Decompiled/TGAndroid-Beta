package defpackage;

import android.os.Build;
public final class tta implements k05, l05 {
    public final bua a;

    @Override
    public final int i() {
        return this.a.Z0();
    }

    @Override
    public final void p(int i) {
        bua buaVar = this.a;
        as3 as3Var = buaVar.m2;
        if (Build.VERSION.SDK_INT >= 31 && as3Var != null) {
            if (nwd.a(i, 4)) {
                as3Var.h(buaVar.X0.e());
            }
            as3Var.e(buaVar.r2, buaVar.b.getWidth(), buaVar.b.getHeight());
        }
    }
}
