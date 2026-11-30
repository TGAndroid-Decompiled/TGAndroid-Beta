package defpackage;

import android.view.View;
public final class jy9 implements View.OnClickListener {
    public final ox0 a;

    public jy9(ox0 ox0Var) {
        this.a = ox0Var;
    }

    @Override
    public final void onClick(View view) {
        ky9 ky9Var = (ky9) this.a.d;
        for (int i = 0; i < ky9Var.e.size(); i++) {
            y57 y57Var = (y57) ky9Var.e.get(i);
            boolean z = ky9Var.I;
            int i2 = pdc.t0;
            if (z) {
                tc4.H(k5.a(i2).a).g(y57Var.F0());
            } else {
                tc4.H(k5.a(i2).a).Y(y57Var.F0(), y57Var, 0, 0);
                vq3.q(ky9Var.d).y();
            }
        }
        ky9Var.d(true);
    }
}
