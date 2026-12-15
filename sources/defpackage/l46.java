package defpackage;

import java.util.List;
public final class l46 implements Runnable {
    public final byte a;
    public final h56 b;

    public l46(h56 h56Var, byte b) {
        this.a = b;
        this.b = h56Var;
    }

    @Override
    public final void run() {
        int d;
        byte b = this.a;
        h56 h56Var = this.b;
        switch (b) {
            case 0:
                exb exbVar = h56Var.B0;
                if (exbVar != null) {
                    h56Var.B0 = null;
                    h56Var.removeView(exbVar);
                    return;
                }
                return;
            case 1:
                if (h56Var.f0 != null) {
                    h56Var.h0.postRunnable(new l46(h56Var, (byte) 4), 200L);
                    return;
                }
                return;
            case 2:
                r58 r58Var = h56Var.M0;
                if (r58Var != null) {
                    r58Var.invalidate();
                    return;
                }
                return;
            case 3:
                r58 r58Var2 = h56Var.M0;
                if (r58Var2 != null) {
                    r58Var2.invalidate();
                    return;
                }
                return;
            case 4:
                h56Var.e0();
                return;
            default:
                boolean z = nf8.e(h56Var.q1).k;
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
                        tc5 tc5Var = new tc5(h56Var, d21Var, d, (byte) 3);
                        f56 f56Var = new f56(h56Var, h56Var.getContext());
                        f56Var.setIcon(d);
                        f56Var.setText(m);
                        f56Var.setSelected(false);
                        f56Var.setOnClickListener(new og5(tc5Var, (byte) 18));
                        f56Var.setOnLongClickListener(new yt(h56Var, (byte) 5));
                        h56Var.t1.a(f56Var, x2f.o(-1, 48));
                        i++;
                    } else {
                        return;
                    }
                }
        }
    }
}
