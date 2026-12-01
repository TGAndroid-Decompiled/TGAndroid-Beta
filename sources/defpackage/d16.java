package defpackage;

import java.util.List;
public final class d16 implements Runnable {
    public final byte a;
    public final z16 b;

    public d16(z16 z16Var, byte b) {
        this.a = b;
        this.b = z16Var;
    }

    @Override
    public final void run() {
        int d;
        byte b = this.a;
        z16 z16Var = this.b;
        switch (b) {
            case 0:
                ksb ksbVar = z16Var.Q0;
                if (ksbVar != null) {
                    z16Var.Q0 = null;
                    z16Var.removeView(ksbVar);
                    return;
                }
                return;
            case 1:
                if (z16Var.u0 != null) {
                    z16Var.w0.postRunnable(new d16(z16Var, (byte) 4), 200L);
                    return;
                }
                return;
            case 2:
                o18 o18Var = z16Var.b1;
                if (o18Var != null) {
                    o18Var.invalidate();
                    return;
                }
                return;
            case 3:
                o18 o18Var2 = z16Var.b1;
                if (o18Var2 != null) {
                    o18Var2.invalidate();
                    return;
                }
                return;
            case 4:
                z16Var.l0();
                return;
            default:
                boolean z = jb8.e(z16Var.F1).k;
                int i = 0;
                while (true) {
                    List list = g11.c;
                    if (i < list.size()) {
                        g11 g11Var = (g11) list.get(i);
                        if (z) {
                            d = g11Var.l();
                        } else {
                            d = g11Var.d();
                        }
                        String m = g11Var.m();
                        k95 k95Var = new k95(z16Var, g11Var, d, (byte) 3);
                        x16 x16Var = new x16(z16Var, z16Var.getContext());
                        x16Var.setIcon(d);
                        x16Var.setText(m);
                        x16Var.setSelected(false);
                        x16Var.setOnClickListener(new td5(k95Var, (byte) 15));
                        x16Var.setOnLongClickListener(new xs(z16Var, (byte) 5));
                        z16Var.I1.a(x16Var, uxe.o(-1, 48));
                        i++;
                    } else {
                        return;
                    }
                }
        }
    }
}
