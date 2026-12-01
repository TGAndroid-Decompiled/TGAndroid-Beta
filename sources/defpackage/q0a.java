package defpackage;

import android.view.View;
public final class q0a implements View.OnClickListener {
    public final zx0 a;

    public q0a(zx0 zx0Var) {
        this.a = zx0Var;
    }

    @Override
    public final void onClick(View view) {
        r0a r0aVar = (r0a) this.a.d;
        for (int i = 0; i < r0aVar.e.size(); i++) {
            z77 z77Var = (z77) r0aVar.e.get(i);
            boolean z = r0aVar.I;
            int i2 = yfc.t0;
            if (z) {
                ud4.H(k5.a(i2).a).g(z77Var.F0());
            } else {
                ud4.H(k5.a(i2).a).Z(z77Var.F0(), z77Var, 0, 0);
                sr3.q(r0aVar.d).y();
            }
        }
        r0aVar.d(true);
    }
}
