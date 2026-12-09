package defpackage;

import java.util.List;
public final class r36 implements Runnable {
    public final byte a;
    public final o46 b;

    public r36(o46 o46Var, byte b) {
        this.a = b;
        this.b = o46Var;
    }

    @Override
    public final void run() {
        int d;
        byte b = this.a;
        o46 o46Var = this.b;
        switch (b) {
            case 0:
                vvb vvbVar = o46Var.A0;
                if (vvbVar != null) {
                    o46Var.A0 = null;
                    o46Var.removeView(vvbVar);
                    return;
                }
                return;
            case 1:
                if (o46Var.e0 != null) {
                    o46Var.g0.postRunnable(new r36(o46Var, (byte) 4), 200L);
                    return;
                }
                return;
            case 2:
                b58 b58Var = o46Var.L0;
                if (b58Var != null) {
                    b58Var.invalidate();
                    return;
                }
                return;
            case 3:
                b58 b58Var2 = o46Var.L0;
                if (b58Var2 != null) {
                    b58Var2.invalidate();
                    return;
                }
                return;
            case 4:
                o46Var.e0();
                return;
            default:
                boolean z = ue8.e(o46Var.p1).k;
                int i = 0;
                while (true) {
                    List list = d21.c;
                    if (i < list.size()) {
                        d21 d21Var = (d21) list.get(i);
                        if (z) {
                            d = d21Var.l();
                        } else {
                            d = d21Var.d();
                        }
                        String m = d21Var.m();
                        yb5 yb5Var = new yb5(o46Var, d21Var, d, (byte) 3);
                        m46 m46Var = new m46(o46Var, o46Var.getContext());
                        m46Var.setIcon(d);
                        m46Var.setText(m);
                        m46Var.setSelected(false);
                        m46Var.setOnClickListener(new tf5(yb5Var, (byte) 17));
                        m46Var.setOnLongClickListener(new xt(o46Var, (byte) 5));
                        o46Var.s1.a(m46Var, k1f.o(-1, 48));
                        i++;
                    } else {
                        return;
                    }
                }
        }
    }
}
