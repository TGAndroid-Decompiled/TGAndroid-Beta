package defpackage;

import java.util.List;
public final class p36 implements Runnable {
    public final byte a;
    public final l46 b;

    public p36(l46 l46Var, byte b) {
        this.a = b;
        this.b = l46Var;
    }

    @Override
    public final void run() {
        int d;
        byte b = this.a;
        l46 l46Var = this.b;
        switch (b) {
            case 0:
                rvb rvbVar = l46Var.A0;
                if (rvbVar != null) {
                    l46Var.A0 = null;
                    l46Var.removeView(rvbVar);
                    return;
                }
                return;
            case 1:
                if (l46Var.e0 != null) {
                    l46Var.g0.postRunnable(new p36(l46Var, (byte) 4), 200L);
                    return;
                }
                return;
            case 2:
                p48 p48Var = l46Var.L0;
                if (p48Var != null) {
                    p48Var.invalidate();
                    return;
                }
                return;
            case 3:
                p48 p48Var2 = l46Var.L0;
                if (p48Var2 != null) {
                    p48Var2.invalidate();
                    return;
                }
                return;
            case 4:
                l46Var.e0();
                return;
            default:
                boolean z = le8.e(l46Var.p1).k;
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
                        yb5 yb5Var = new yb5(l46Var, d21Var, d, (byte) 3);
                        j46 j46Var = new j46(l46Var, l46Var.getContext());
                        j46Var.setIcon(d);
                        j46Var.setText(m);
                        j46Var.setSelected(false);
                        j46Var.setOnClickListener(new tf5(yb5Var, (byte) 18));
                        j46Var.setOnLongClickListener(new xt(l46Var, (byte) 5));
                        l46Var.s1.a(j46Var, b1f.o(-1, 48));
                        i++;
                    } else {
                        return;
                    }
                }
        }
    }
}
