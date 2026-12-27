package defpackage;

import java.util.List;
public final class ua6 implements Runnable {
    public final byte a;
    public final rb6 b;

    public ua6(rb6 rb6Var, byte b) {
        this.a = b;
        this.b = rb6Var;
    }

    @Override
    public final void run() {
        int d;
        byte b = this.a;
        rb6 rb6Var = this.b;
        switch (b) {
            case 0:
                xqd xqdVar = rb6Var.E0;
                if (xqdVar != null) {
                    rb6Var.E0 = null;
                    rb6Var.removeView(xqdVar);
                    return;
                }
                return;
            case 1:
                if (rb6Var.i0 != null) {
                    rb6Var.k0.postRunnable(new ua6(rb6Var, (byte) 4), 200L);
                    return;
                }
                return;
            case 2:
                vd8 vd8Var = rb6Var.P0;
                if (vd8Var != null) {
                    vd8Var.invalidate();
                    return;
                }
                return;
            case 3:
                vd8 vd8Var2 = rb6Var.P0;
                if (vd8Var2 != null) {
                    vd8Var2.invalidate();
                    return;
                }
                return;
            case 4:
                rb6Var.f0();
                return;
            default:
                boolean z = rn8.e(rb6Var.u1).k;
                int i = 0;
                while (true) {
                    List list = o31.c;
                    if (i < list.size()) {
                        o31 o31Var = (o31) list.get(i);
                        if (z) {
                            d = o31Var.l();
                        } else {
                            d = o31Var.d();
                        }
                        String m = o31Var.m();
                        pf5 pf5Var = new pf5(rb6Var, o31Var, d, (byte) 4);
                        pb6 pb6Var = new pb6(rb6Var, rb6Var.getContext());
                        pb6Var.setIcon(d);
                        pb6Var.setText(m);
                        pb6Var.setSelected(false);
                        pb6Var.setOnClickListener(new t75(pf5Var, (byte) 21));
                        pb6Var.setOnLongClickListener(new yu(rb6Var, (byte) 6));
                        rb6Var.x1.a(pb6Var, tzg.o(-1, 48));
                        i++;
                    } else {
                        return;
                    }
                }
        }
    }
}
