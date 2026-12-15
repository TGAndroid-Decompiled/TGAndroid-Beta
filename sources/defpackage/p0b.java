package defpackage;

import android.os.Build;
public final class p0b implements h45, i45 {
    public final x0b a;

    @Override
    public final int h() {
        return this.a.T0();
    }

    @Override
    public final void q(int i) {
        x0b x0bVar = this.a;
        st3 st3Var = x0bVar.i2;
        if (Build.VERSION.SDK_INT >= 31 && st3Var != null) {
            if (j4e.a(i, 4)) {
                st3Var.h(x0bVar.V0.e());
            }
            st3Var.e(x0bVar.n2, x0bVar.b.getWidth(), x0bVar.b.getHeight());
        }
    }
}
