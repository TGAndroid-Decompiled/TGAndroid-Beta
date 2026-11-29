package defpackage;

import android.view.View;
public final class tz5 implements View.OnClickListener {
    public final byte a;
    public final t06 b;

    public tz5(t06 t06Var, byte b) {
        this.a = b;
        this.b = t06Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        t06 t06Var = this.b;
        switch (b) {
            case 0:
                if (t06Var.J0) {
                    t06Var.t0(null, true);
                    return;
                } else {
                    t06Var.E0(0);
                    return;
                }
            case 1:
                int i = t06Var.W0;
                t06Var.E0(1);
                t06Var.postDelayed(new xz5(t06Var, (byte) 1), 350L);
                h06 h06Var = new h06(t06Var, t06Var.getContext(), t06Var.G1);
                t06Var.Q1 = h06Var;
                h06Var.y1 = new a06(t06Var);
                h06Var.K0(new q22(t06Var, (byte) 4));
                h06Var.setOnDismissListener(new c06(t06Var, h06Var, i, (byte) 0));
                h06Var.show();
                t06Var.q0(true);
                return;
            case 2:
                t06Var.g0();
                m8 m8Var = t06Var.H1;
                if (m8Var != null && m8Var.isShowing()) {
                    t06Var.H1.d(true);
                    return;
                }
                return;
            case 3:
                t06Var.n0();
                return;
            default:
                t06Var.E0(2);
                if (!(t06Var.I0 instanceof tob)) {
                    t06Var.f0(true);
                    return;
                }
                return;
        }
    }
}
