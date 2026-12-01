package defpackage;

import java.util.List;
public final class c16 implements Runnable {
    public final byte a;
    public final y16 b;

    public c16(y16 y16Var, byte b) {
        this.a = b;
        this.b = y16Var;
    }

    @Override
    public final void run() {
        int d;
        byte b = this.a;
        y16 y16Var = this.b;
        switch (b) {
            case 0:
                msb msbVar = y16Var.Q0;
                if (msbVar != null) {
                    y16Var.Q0 = null;
                    y16Var.removeView(msbVar);
                    return;
                }
                return;
            case 1:
                if (y16Var.u0 != null) {
                    y16Var.w0.postRunnable(new c16(y16Var, (byte) 4), 200L);
                    return;
                }
                return;
            case 2:
                p18 p18Var = y16Var.b1;
                if (p18Var != null) {
                    p18Var.invalidate();
                    return;
                }
                return;
            case 3:
                p18 p18Var2 = y16Var.b1;
                if (p18Var2 != null) {
                    p18Var2.invalidate();
                    return;
                }
                return;
            case 4:
                y16Var.k0();
                return;
            default:
                boolean z = kb8.e(y16Var.F1).k;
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
                        j95 j95Var = new j95(y16Var, g11Var, d, (byte) 3);
                        w16 w16Var = new w16(y16Var, y16Var.getContext());
                        w16Var.setIcon(d);
                        w16Var.setText(m);
                        w16Var.setSelected(false);
                        w16Var.setOnClickListener(new sd5(j95Var, (byte) 15));
                        w16Var.setOnLongClickListener(new xs(y16Var, (byte) 5));
                        y16Var.I1.a(w16Var, vxe.o(-1, 48));
                        i++;
                    } else {
                        return;
                    }
                }
        }
    }
}
