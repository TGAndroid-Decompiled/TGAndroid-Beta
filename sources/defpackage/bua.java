package defpackage;

import android.os.Build;
public final class bua implements f35, g35 {
    public final iua a;

    @Override
    public final int h() {
        return this.a.U0();
    }

    @Override
    public final void r(int i) {
        iua iuaVar = this.a;
        ts3 ts3Var = iuaVar.l2;
        if (Build.VERSION.SDK_INT >= 31 && ts3Var != null) {
            if (o3h.a(i, 4)) {
                ts3Var.h(iuaVar.Y0.e());
            }
            ts3Var.e(iuaVar.q2, iuaVar.b.getWidth(), iuaVar.b.getHeight());
        }
    }
}
