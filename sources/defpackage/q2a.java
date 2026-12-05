package defpackage;

import android.view.View;
public final class q2a implements View.OnClickListener {
    public final my0 a;

    public q2a(my0 my0Var) {
        this.a = my0Var;
    }

    @Override
    public final void onClick(View view) {
        r2a r2aVar = (r2a) this.a.d;
        for (int i = 0; i < r2aVar.e.size(); i++) {
            e97 e97Var = (e97) r2aVar.e.get(i);
            boolean z = r2aVar.I;
            int i2 = nic.t0;
            if (z) {
                ze4.H(k5.a(i2).a).g(e97Var.F0());
            } else {
                ze4.H(k5.a(i2).a).Z(e97Var.F0(), e97Var, 0, 0);
                os3.q(r2aVar.d).y();
            }
        }
        r2aVar.d(true);
    }
}
