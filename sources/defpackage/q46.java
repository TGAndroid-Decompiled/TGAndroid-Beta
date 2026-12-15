package defpackage;

import java.util.List;
public final class q46 implements Runnable {
    public final byte a;
    public final m56 b;

    public q46(m56 m56Var, byte b) {
        this.a = b;
        this.b = m56Var;
    }

    @Override
    public final void run() {
        int d;
        byte b = this.a;
        m56 m56Var = this.b;
        switch (b) {
            case 0:
                pxb pxbVar = m56Var.B0;
                if (pxbVar != null) {
                    m56Var.B0 = null;
                    m56Var.removeView(pxbVar);
                    return;
                }
                return;
            case 1:
                if (m56Var.f0 != null) {
                    m56Var.h0.postRunnable(new q46(m56Var, (byte) 4), 200L);
                    return;
                }
                return;
            case 2:
                x58 x58Var = m56Var.M0;
                if (x58Var != null) {
                    x58Var.invalidate();
                    return;
                }
                return;
            case 3:
                x58 x58Var2 = m56Var.M0;
                if (x58Var2 != null) {
                    x58Var2.invalidate();
                    return;
                }
                return;
            case 4:
                m56Var.e0();
                return;
            default:
                boolean z = tf8.e(m56Var.q1).k;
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
                        yc5 yc5Var = new yc5(m56Var, d21Var, d, (byte) 3);
                        k56 k56Var = new k56(m56Var, m56Var.getContext());
                        k56Var.setIcon(d);
                        k56Var.setText(m);
                        k56Var.setSelected(false);
                        k56Var.setOnClickListener(new tg5(yc5Var, (byte) 18));
                        k56Var.setOnLongClickListener(new yt(m56Var, (byte) 5));
                        m56Var.t1.a(k56Var, l3f.o(-1, 48));
                        i++;
                    } else {
                        return;
                    }
                }
        }
    }
}
