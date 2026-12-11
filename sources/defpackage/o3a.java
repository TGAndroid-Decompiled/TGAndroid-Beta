package defpackage;

import android.view.View;
public final class o3a implements View.OnClickListener {
    public final wy0 a;

    public o3a(wy0 wy0Var) {
        this.a = wy0Var;
    }

    @Override
    public final void onClick(View view) {
        p3a p3aVar = (p3a) this.a.d;
        for (int i = 0; i < p3aVar.e.size(); i++) {
            ca7 ca7Var = (ca7) p3aVar.e.get(i);
            boolean z = p3aVar.I;
            int i2 = djc.t0;
            if (z) {
                gf4.H(k5.a(i2).a).g(ca7Var.F0());
            } else {
                gf4.H(k5.a(i2).a).Z(ca7Var.F0(), ca7Var, 0, 0);
                us3.q(p3aVar.d).y();
            }
        }
        p3aVar.d(true);
    }
}
