package defpackage;

import java.util.List;
public final class cb6 implements Runnable {
    public final byte a;
    public final zb6 b;

    public cb6(zb6 zb6Var, byte b) {
        this.a = b;
        this.b = zb6Var;
    }

    @Override
    public final void run() {
        int d;
        byte b = this.a;
        zb6 zb6Var = this.b;
        switch (b) {
            case 0:
                t7c t7cVar = zb6Var.E0;
                if (t7cVar != null) {
                    zb6Var.E0 = null;
                    zb6Var.removeView(t7cVar);
                    return;
                }
                return;
            case 1:
                if (zb6Var.i0 != null) {
                    zb6Var.k0.postRunnable(new cb6(zb6Var, (byte) 4), 200L);
                    return;
                }
                return;
            case 2:
                ae8 ae8Var = zb6Var.P0;
                if (ae8Var != null) {
                    ae8Var.invalidate();
                    return;
                }
                return;
            case 3:
                ae8 ae8Var2 = zb6Var.P0;
                if (ae8Var2 != null) {
                    ae8Var2.invalidate();
                    return;
                }
                return;
            case 4:
                zb6Var.e0();
                return;
            default:
                boolean z = vn8.e(zb6Var.u1).k;
                int i = 0;
                while (true) {
                    List list = u31.c;
                    if (i < list.size()) {
                        u31 u31Var = (u31) list.get(i);
                        if (z) {
                            d = u31Var.l();
                        } else {
                            d = u31Var.d();
                        }
                        String m = u31Var.m();
                        xf5 xf5Var = new xf5(zb6Var, u31Var, d, (byte) 4);
                        xb6 xb6Var = new xb6(zb6Var, zb6Var.getContext());
                        xb6Var.setIcon(d);
                        xb6Var.setText(m);
                        xb6Var.setSelected(false);
                        xb6Var.setOnClickListener(new e95(xf5Var, (byte) 20));
                        xb6Var.setOnLongClickListener(new av(zb6Var, (byte) 6));
                        zb6Var.x1.a(xb6Var, mgf.o(-1, 48));
                        i++;
                    } else {
                        return;
                    }
                }
        }
    }
}
