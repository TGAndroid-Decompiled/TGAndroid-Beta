package defpackage;

import java.util.List;
public final class u96 implements Runnable {
    public final byte a;
    public final ra6 b;

    public u96(ra6 ra6Var, byte b) {
        this.a = b;
        this.b = ra6Var;
    }

    @Override
    public final void run() {
        int d;
        byte b = this.a;
        ra6 ra6Var = this.b;
        switch (b) {
            case 0:
                r5c r5cVar = ra6Var.E0;
                if (r5cVar != null) {
                    ra6Var.E0 = null;
                    ra6Var.removeView(r5cVar);
                    return;
                }
                return;
            case 1:
                if (ra6Var.i0 != null) {
                    ra6Var.k0.postRunnable(new u96(ra6Var, (byte) 4), 200L);
                    return;
                }
                return;
            case 2:
                lc8 lc8Var = ra6Var.P0;
                if (lc8Var != null) {
                    lc8Var.invalidate();
                    return;
                }
                return;
            case 3:
                lc8 lc8Var2 = ra6Var.P0;
                if (lc8Var2 != null) {
                    lc8Var2.invalidate();
                    return;
                }
                return;
            case 4:
                ra6Var.e0();
                return;
            default:
                boolean z = jm8.e(ra6Var.t1).k;
                int i = 0;
                while (true) {
                    List list = u21.c;
                    if (i < list.size()) {
                        u21 u21Var = (u21) list.get(i);
                        if (z) {
                            d = u21Var.l();
                        } else {
                            d = u21Var.d();
                        }
                        String m = u21Var.m();
                        rh5 rh5Var = new rh5(ra6Var, u21Var, d, (byte) 3);
                        pa6 pa6Var = new pa6(ra6Var, ra6Var.getContext());
                        pa6Var.setIcon(d);
                        pa6Var.setText(m);
                        pa6Var.setSelected(false);
                        pa6Var.setOnClickListener(new ck5(rh5Var, (byte) 19));
                        pa6Var.setOnLongClickListener(new au(ra6Var, (byte) 6));
                        ra6Var.w1.a(pa6Var, zdf.o(-1, 48));
                        i++;
                    } else {
                        return;
                    }
                }
        }
    }
}
