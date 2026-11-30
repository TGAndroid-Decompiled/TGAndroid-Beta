package defpackage;

import java.util.List;
import org.telegram.ui.ActionBar.e;
public final class kz7 implements Runnable {
    public final byte a;
    public final h08 b;

    public kz7(h08 h08Var, byte b) {
        this.a = b;
        this.b = h08Var;
    }

    @Override
    public final void run() {
        int d;
        byte b = this.a;
        h08 h08Var = this.b;
        switch (b) {
            case 0:
                k08 k08Var = h08Var.T0;
                if (k08Var != null) {
                    k08Var.invalidate();
                    return;
                }
                return;
            case 1:
                new io8((e) new qu0(h08Var, (byte) 8), 14, true).show();
                return;
            case 2:
                k08 k08Var2 = h08Var.T0;
                if (k08Var2 != null) {
                    k08Var2.invalidate();
                    return;
                }
                return;
            case 3:
                h08Var.y0(false);
                return;
            default:
                boolean z = fa8.e(h08Var.v1).k;
                int i = 0;
                while (true) {
                    List list = v01.c;
                    if (i < list.size()) {
                        v01 v01Var = (v01) list.get(i);
                        if (z) {
                            d = v01Var.l();
                        } else {
                            d = v01Var.d();
                        }
                        String m = v01Var.m();
                        m85 m85Var = new m85(h08Var, v01Var, d, (byte) 20);
                        f08 f08Var = new f08(h08Var, h08Var.getContext());
                        f08Var.setIcon(d);
                        f08Var.setText(m);
                        f08Var.setSelected(false);
                        f08Var.setOnClickListener(new tt7(m85Var, (byte) 2));
                        f08Var.setOnLongClickListener(new ys(h08Var, (byte) 6));
                        h08Var.y1.a(f08Var, rwe.o(-1, 48));
                        i++;
                    } else {
                        return;
                    }
                }
        }
    }
}
