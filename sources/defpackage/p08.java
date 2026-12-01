package defpackage;

import java.util.List;
import org.telegram.ui.ActionBar.e;
public final class p08 implements Runnable {
    public final byte a;
    public final m18 b;

    public p08(m18 m18Var, byte b) {
        this.a = b;
        this.b = m18Var;
    }

    @Override
    public final void run() {
        int d;
        byte b = this.a;
        m18 m18Var = this.b;
        switch (b) {
            case 0:
                p18 p18Var = m18Var.T0;
                if (p18Var != null) {
                    p18Var.invalidate();
                    return;
                }
                return;
            case 1:
                new op8((e) new cv0(m18Var, (byte) 8), 14, true).show();
                return;
            case 2:
                p18 p18Var2 = m18Var.T0;
                if (p18Var2 != null) {
                    p18Var2.invalidate();
                    return;
                }
                return;
            case 3:
                m18Var.y0(false);
                return;
            default:
                boolean z = kb8.e(m18Var.v1).k;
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
                        j95 j95Var = new j95(m18Var, g11Var, d, (byte) 21);
                        k18 k18Var = new k18(m18Var, m18Var.getContext());
                        k18Var.setIcon(d);
                        k18Var.setText(m);
                        k18Var.setSelected(false);
                        k18Var.setOnClickListener(new yu7(j95Var, (byte) 2));
                        k18Var.setOnLongClickListener(new xs(m18Var, (byte) 6));
                        m18Var.y1.a(k18Var, vxe.o(-1, 48));
                        i++;
                    } else {
                        return;
                    }
                }
        }
    }
}
