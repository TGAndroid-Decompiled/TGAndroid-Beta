package defpackage;

import android.os.Build;
public final class j4a implements l05, k05 {
    public final k4a a;

    public j4a(k4a k4aVar) {
        this.a = k4aVar;
    }

    @Override
    public final int i() {
        return brb.v0(brb.d6, this.a.J0);
    }

    @Override
    public final void p(int i) {
        k4a k4aVar = this.a;
        as3 as3Var = k4aVar.g2;
        if (Build.VERSION.SDK_INT >= 31 && as3Var != null) {
            if (nwd.a(i, 4)) {
                as3Var.h(k4aVar.X0.e());
            }
            as3Var.e(k4aVar.i2, k4aVar.b.getWidth(), k4aVar.b.getHeight());
        }
    }
}
