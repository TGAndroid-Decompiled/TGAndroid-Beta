package defpackage;

import android.view.View;
public final class s0a implements View.OnClickListener {
    public final zx0 a;

    public s0a(zx0 zx0Var) {
        this.a = zx0Var;
    }

    @Override
    public final void onClick(View view) {
        t0a t0aVar = (t0a) this.a.d;
        for (int i = 0; i < t0aVar.e.size(); i++) {
            a87 a87Var = (a87) t0aVar.e.get(i);
            boolean z = t0aVar.I;
            int i2 = bgc.t0;
            if (z) {
                vd4.H(k5.a(i2).a).g(a87Var.F0());
            } else {
                vd4.H(k5.a(i2).a).Z(a87Var.F0(), a87Var, 0, 0);
                tr3.q(t0aVar.d).y();
            }
        }
        t0aVar.d(true);
    }
}
