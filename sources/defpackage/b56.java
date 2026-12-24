package defpackage;

import java.util.List;
public final class b56 implements Runnable {
    public final byte a;
    public final y56 b;

    public b56(y56 y56Var, byte b) {
        this.a = b;
        this.b = y56Var;
    }

    @Override
    public final void run() {
        int d;
        byte b = this.a;
        y56 y56Var = this.b;
        switch (b) {
            case 0:
                wzb wzbVar = y56Var.B0;
                if (wzbVar != null) {
                    y56Var.B0 = null;
                    y56Var.removeView(wzbVar);
                    return;
                }
                return;
            case 1:
                if (y56Var.f0 != null) {
                    y56Var.h0.postRunnable(new b56(y56Var, (byte) 4), 200L);
                    return;
                }
                return;
            case 2:
                o78 o78Var = y56Var.M0;
                if (o78Var != null) {
                    o78Var.invalidate();
                    return;
                }
                return;
            case 3:
                o78 o78Var2 = y56Var.M0;
                if (o78Var2 != null) {
                    o78Var2.invalidate();
                    return;
                }
                return;
            case 4:
                y56Var.f0();
                return;
            default:
                boolean z = hh8.e(y56Var.r1).k;
                int i = 0;
                while (true) {
                    List list = a21.c;
                    if (i < list.size()) {
                        a21 a21Var = (a21) list.get(i);
                        if (z) {
                            d = a21Var.l();
                        } else {
                            d = a21Var.d();
                        }
                        String m = a21Var.m();
                        ga5 ga5Var = new ga5(y56Var, a21Var, d, (byte) 4);
                        w56 w56Var = new w56(y56Var, y56Var.getContext());
                        w56Var.setIcon(d);
                        w56Var.setText(m);
                        w56Var.setSelected(false);
                        w56Var.setOnClickListener(new uf5(ga5Var, (byte) 19));
                        w56Var.setOnLongClickListener(new yt(y56Var, (byte) 5));
                        y56Var.u1.a(w56Var, n6f.o(-1, 48));
                        i++;
                    } else {
                        return;
                    }
                }
        }
    }
}
