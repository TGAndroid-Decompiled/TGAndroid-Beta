package defpackage;

import android.view.View;
public final class b06 implements View.OnClickListener {
    public final byte a;
    public final b16 b;

    public b06(b16 b16Var, byte b) {
        this.a = b;
        this.b = b16Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        b16 b16Var = this.b;
        switch (b) {
            case 0:
                if (b16Var.J0) {
                    b16Var.t0(null, true);
                    return;
                } else {
                    b16Var.E0(0);
                    return;
                }
            case 1:
                int i = b16Var.W0;
                b16Var.E0(1);
                b16Var.postDelayed(new f06(b16Var, (byte) 1), 350L);
                p06 p06Var = new p06(b16Var, b16Var.getContext(), b16Var.G1);
                b16Var.Q1 = p06Var;
                p06Var.y1 = new i06(b16Var);
                p06Var.K0(new u12(b16Var, (byte) 4));
                p06Var.setOnDismissListener(new k06(b16Var, p06Var, i, (byte) 0));
                p06Var.show();
                b16Var.q0(true);
                return;
            case 2:
                b16Var.g0();
                m8 m8Var = b16Var.H1;
                if (m8Var != null && m8Var.isShowing()) {
                    b16Var.H1.d(true);
                    return;
                }
                return;
            case 3:
                b16Var.n0();
                return;
            default:
                b16Var.E0(2);
                if (!(b16Var.I0 instanceof ppb)) {
                    b16Var.f0(true);
                    return;
                }
                return;
        }
    }
}
