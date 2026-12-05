package defpackage;

import java.util.List;
public final class h26 implements Runnable {
    public final byte a;
    public final d36 b;

    public h26(d36 d36Var, byte b) {
        this.a = b;
        this.b = d36Var;
    }

    @Override
    public final void run() {
        int d;
        byte b = this.a;
        d36 d36Var = this.b;
        switch (b) {
            case 0:
                tub tubVar = d36Var.U0;
                if (tubVar != null) {
                    d36Var.U0 = null;
                    d36Var.removeView(tubVar);
                    return;
                }
                return;
            case 1:
                if (d36Var.y0 != null) {
                    d36Var.A0.postRunnable(new h26(d36Var, (byte) 4), 200L);
                    return;
                }
                return;
            case 2:
                m38 m38Var = d36Var.f1;
                if (m38Var != null) {
                    m38Var.invalidate();
                    return;
                }
                return;
            case 3:
                m38 m38Var2 = d36Var.f1;
                if (m38Var2 != null) {
                    m38Var2.invalidate();
                    return;
                }
                return;
            case 4:
                d36Var.m0();
                return;
            default:
                boolean z = id8.e(d36Var.J1).k;
                int i = 0;
                while (true) {
                    List list = t11.c;
                    if (i < list.size()) {
                        t11 t11Var = (t11) list.get(i);
                        if (z) {
                            d = t11Var.l();
                        } else {
                            d = t11Var.d();
                        }
                        String m = t11Var.m();
                        na5 na5Var = new na5(d36Var, t11Var, d, (byte) 3);
                        b36 b36Var = new b36(d36Var, d36Var.getContext());
                        b36Var.setIcon(d);
                        b36Var.setText(m);
                        b36Var.setSelected(false);
                        b36Var.setOnClickListener(new ve5(na5Var, (byte) 15));
                        b36Var.setOnLongClickListener(new mt(d36Var, (byte) 5));
                        d36Var.M1.a(b36Var, j0f.o(-1, 48));
                        i++;
                    } else {
                        return;
                    }
                }
        }
    }
}
