package defpackage;

import android.view.View;
public final class v6a implements View.OnClickListener {
    public final sy0 a;

    public v6a(sy0 sy0Var) {
        this.a = sy0Var;
    }

    @Override
    public final void onClick(View view) {
        w6a w6aVar = (w6a) this.a.d;
        for (int i = 0; i < w6aVar.e.size(); i++) {
            fc7 fc7Var = (fc7) w6aVar.e.get(i);
            boolean z = w6aVar.I;
            int i2 = znc.t0;
            if (z) {
                uf4.I(k5.a(i2).a).g(fc7Var.I0());
            } else {
                uf4.I(k5.a(i2).a).a0(fc7Var.I0(), fc7Var, 0, 0);
                ot3.q(w6aVar.d).y();
            }
        }
        w6aVar.d(true);
    }
}
