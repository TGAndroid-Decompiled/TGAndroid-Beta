package defpackage;

import android.view.View;
public final class j1a implements View.OnClickListener {
    public final ly0 a;

    public j1a(ly0 ly0Var) {
        this.a = ly0Var;
    }

    @Override
    public final void onClick(View view) {
        k1a k1aVar = (k1a) this.a.d;
        for (int i = 0; i < k1aVar.e.size(); i++) {
            s87 s87Var = (s87) k1aVar.e.get(i);
            boolean z = k1aVar.I;
            int i2 = xgc.t0;
            if (z) {
                pe4.H(k5.a(i2).a).g(s87Var.F0());
            } else {
                pe4.H(k5.a(i2).a).Z(s87Var.F0(), s87Var, 0, 0);
                ms3.q(k1aVar.d).y();
            }
        }
        k1aVar.d(true);
    }
}
