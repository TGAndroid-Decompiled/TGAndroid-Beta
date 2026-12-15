package defpackage;

import java.util.List;
public final class n46 implements Runnable {
    public final byte a;
    public final j56 b;

    public n46(j56 j56Var, byte b) {
        this.a = b;
        this.b = j56Var;
    }

    @Override
    public final void run() {
        int d;
        byte b = this.a;
        j56 j56Var = this.b;
        switch (b) {
            case 0:
                lxb lxbVar = j56Var.B0;
                if (lxbVar != null) {
                    j56Var.B0 = null;
                    j56Var.removeView(lxbVar);
                    return;
                }
                return;
            case 1:
                if (j56Var.f0 != null) {
                    j56Var.h0.postRunnable(new n46(j56Var, (byte) 4), 200L);
                    return;
                }
                return;
            case 2:
                u58 u58Var = j56Var.M0;
                if (u58Var != null) {
                    u58Var.invalidate();
                    return;
                }
                return;
            case 3:
                u58 u58Var2 = j56Var.M0;
                if (u58Var2 != null) {
                    u58Var2.invalidate();
                    return;
                }
                return;
            case 4:
                j56Var.e0();
                return;
            default:
                boolean z = qf8.e(j56Var.q1).k;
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
                        vc5 vc5Var = new vc5(j56Var, d21Var, d, (byte) 3);
                        h56 h56Var = new h56(j56Var, j56Var.getContext());
                        h56Var.setIcon(d);
                        h56Var.setText(m);
                        h56Var.setSelected(false);
                        h56Var.setOnClickListener(new qg5(vc5Var, (byte) 18));
                        h56Var.setOnLongClickListener(new yt(j56Var, (byte) 5));
                        j56Var.t1.a(h56Var, h3f.o(-1, 48));
                        i++;
                    } else {
                        return;
                    }
                }
        }
    }
}
