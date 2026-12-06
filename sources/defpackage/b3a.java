package defpackage;

import android.view.View;
public final class b3a implements View.OnClickListener {
    public final ry0 a;

    public b3a(ry0 ry0Var) {
        this.a = ry0Var;
    }

    @Override
    public final void onClick(View view) {
        c3a c3aVar = (c3a) this.a.d;
        for (int i = 0; i < c3aVar.e.size(); i++) {
            k97 k97Var = (k97) c3aVar.e.get(i);
            boolean z = c3aVar.I;
            int i2 = uic.t0;
            if (z) {
                df4.H(k5.a(i2).a).g(k97Var.F0());
            } else {
                df4.H(k5.a(i2).a).Z(k97Var.F0(), k97Var, 0, 0);
                ss3.q(c3aVar.d).y();
            }
        }
        c3aVar.d(true);
    }
}
