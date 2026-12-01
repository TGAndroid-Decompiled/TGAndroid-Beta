package defpackage;

import java.util.List;
import org.telegram.ui.ActionBar.e;
public final class o08 implements Runnable {
    public final byte a;
    public final l18 b;

    public o08(l18 l18Var, byte b) {
        this.a = b;
        this.b = l18Var;
    }

    @Override
    public final void run() {
        int d;
        byte b = this.a;
        l18 l18Var = this.b;
        switch (b) {
            case 0:
                o18 o18Var = l18Var.T0;
                if (o18Var != null) {
                    o18Var.invalidate();
                    return;
                }
                return;
            case 1:
                new np8((e) new cv0(l18Var, (byte) 8), 14, true).show();
                return;
            case 2:
                o18 o18Var2 = l18Var.T0;
                if (o18Var2 != null) {
                    o18Var2.invalidate();
                    return;
                }
                return;
            case 3:
                l18Var.y0(false);
                return;
            default:
                boolean z = jb8.e(l18Var.v1).k;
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
                        k95 k95Var = new k95(l18Var, g11Var, d, (byte) 20);
                        j18 j18Var = new j18(l18Var, l18Var.getContext());
                        j18Var.setIcon(d);
                        j18Var.setText(m);
                        j18Var.setSelected(false);
                        j18Var.setOnClickListener(new xu7(k95Var, (byte) 2));
                        j18Var.setOnLongClickListener(new xs(l18Var, (byte) 6));
                        l18Var.y1.a(j18Var, uxe.o(-1, 48));
                        i++;
                    } else {
                        return;
                    }
                }
        }
    }
}
