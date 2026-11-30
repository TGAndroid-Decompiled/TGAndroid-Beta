package defpackage;

import android.os.Build;
public final class i5a implements k05, j05 {
    public final j5a a;

    public i5a(j5a j5aVar) {
        this.a = j5aVar;
    }

    @Override
    public final int g() {
        return xrb.v0(xrb.d6, this.a.J0);
    }

    @Override
    public final void j(int i) {
        j5a j5aVar = this.a;
        gr3 gr3Var = j5aVar.g2;
        if (Build.VERSION.SDK_INT >= 31 && gr3Var != null) {
            if (uxd.a(i, 4)) {
                gr3Var.h(j5aVar.X0.e());
            }
            gr3Var.e(j5aVar.i2, j5aVar.b.getWidth(), j5aVar.b.getHeight());
        }
    }
}
