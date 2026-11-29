package defpackage;

import android.view.View;
public final class ry9 implements View.OnClickListener {
    public final ny0 a;

    public ry9(ny0 ny0Var) {
        this.a = ny0Var;
    }

    @Override
    public final void onClick(View view) {
        sy9 sy9Var = (sy9) this.a.d;
        for (int i = 0; i < sy9Var.e.size(); i++) {
            s67 s67Var = (s67) sy9Var.e.get(i);
            boolean z = sy9Var.I;
            int i2 = aec.t0;
            if (z) {
                ad4.G(k5.a(i2).a).f(s67Var.F0());
            } else {
                ad4.G(k5.a(i2).a).X(s67Var.F0(), s67Var, 0, 0);
                sr3.q(sy9Var.d).y();
            }
        }
        sy9Var.d(true);
    }
}
