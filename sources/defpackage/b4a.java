package defpackage;

import android.os.Build;
public final class b4a implements pz4, oz4 {
    public final c4a a;

    public b4a(c4a c4aVar) {
        this.a = c4aVar;
    }

    @Override
    public final int h() {
        return pqb.v0(pqb.d6, this.a.J0);
    }

    @Override
    public final void q(int i) {
        c4a c4aVar = this.a;
        dr3 dr3Var = c4aVar.g2;
        if (Build.VERSION.SDK_INT >= 31 && dr3Var != null) {
            if (svd.a(i, 4)) {
                dr3Var.h(c4aVar.X0.e());
            }
            dr3Var.e(c4aVar.i2, c4aVar.b.getWidth(), c4aVar.b.getHeight());
        }
    }
}
