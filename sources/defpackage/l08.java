package defpackage;

import java.util.List;
import org.telegram.ui.ActionBar.e;
public final class l08 implements Runnable {
    public final byte a;
    public final i18 b;

    public l08(i18 i18Var, byte b) {
        this.a = b;
        this.b = i18Var;
    }

    @Override
    public final void run() {
        int d;
        byte b = this.a;
        i18 i18Var = this.b;
        switch (b) {
            case 0:
                l18 l18Var = i18Var.T0;
                if (l18Var != null) {
                    l18Var.invalidate();
                    return;
                }
                return;
            case 1:
                new kp8((e) new cv0(i18Var, (byte) 8), 14, true).show();
                return;
            case 2:
                l18 l18Var2 = i18Var.T0;
                if (l18Var2 != null) {
                    l18Var2.invalidate();
                    return;
                }
                return;
            case 3:
                i18Var.y0(false);
                return;
            default:
                boolean z = gb8.e(i18Var.v1).k;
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
                        j95 j95Var = new j95(i18Var, g11Var, d, (byte) 20);
                        g18 g18Var = new g18(i18Var, i18Var.getContext());
                        g18Var.setIcon(d);
                        g18Var.setText(m);
                        g18Var.setSelected(false);
                        g18Var.setOnClickListener(new uu7(j95Var, (byte) 2));
                        g18Var.setOnLongClickListener(new xs(i18Var, (byte) 6));
                        i18Var.y1.a(g18Var, rxe.o(-1, 48));
                        i++;
                    } else {
                        return;
                    }
                }
        }
    }
}
