package defpackage;

import android.os.Build;
public final class t5a implements g35, f35 {
    public final u5a a;

    public t5a(u5a u5aVar) {
        this.a = u5aVar;
    }

    @Override
    public final int h() {
        return ave.u0(ave.X5, this.a.K0);
    }

    @Override
    public final void r(int i) {
        u5a u5aVar = this.a;
        ts3 ts3Var = u5aVar.f2;
        if (Build.VERSION.SDK_INT >= 31 && ts3Var != null) {
            if (o3h.a(i, 4)) {
                ts3Var.h(u5aVar.Y0.e());
            }
            ts3Var.e(u5aVar.h2, u5aVar.b.getWidth(), u5aVar.b.getHeight());
        }
    }
}
