package defpackage;

import android.view.View;
public final class t4a implements View.OnClickListener {
    public final wy0 a;

    public t4a(wy0 wy0Var) {
        this.a = wy0Var;
    }

    @Override
    public final void onClick(View view) {
        u4a u4aVar = (u4a) this.a.d;
        for (int i = 0; i < u4aVar.e.size(); i++) {
            xa7 xa7Var = (xa7) u4aVar.e.get(i);
            boolean z = u4aVar.I;
            int i2 = wkc.t0;
            if (z) {
                uf4.H(k5.a(i2).a).g(xa7Var.F0());
            } else {
                uf4.H(k5.a(i2).a).Z(xa7Var.F0(), xa7Var, 0, 0);
                it3.q(u4aVar.d).y();
            }
        }
        u4aVar.d(true);
    }
}
