package defpackage;

import java.util.List;
import org.telegram.ui.ActionBar.e;
public final class dy7 implements Runnable {
    public final byte a;
    public final az7 b;

    public dy7(az7 az7Var, byte b) {
        this.a = b;
        this.b = az7Var;
    }

    @Override
    public final void run() {
        int d;
        byte b = this.a;
        az7 az7Var = this.b;
        switch (b) {
            case 0:
                dz7 dz7Var = az7Var.N0;
                if (dz7Var != null) {
                    dz7Var.invalidate();
                    return;
                }
                return;
            case 1:
                new an8((e) new qu0(az7Var, (byte) 8), 14, true).show();
                return;
            case 2:
                dz7 dz7Var2 = az7Var.N0;
                if (dz7Var2 != null) {
                    dz7Var2.invalidate();
                    return;
                }
                return;
            case 3:
                az7Var.y0(false);
                return;
            default:
                boolean z = y88.e(az7Var.p1).k;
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
                        i75 i75Var = new i75(az7Var, v01Var, d, (byte) 20);
                        yy7 yy7Var = new yy7(az7Var, az7Var.getContext());
                        yy7Var.setIcon(d);
                        yy7Var.setText(m);
                        yy7Var.setSelected(false);
                        yy7Var.setOnClickListener(new ls7(i75Var, (byte) 2));
                        yy7Var.setOnLongClickListener(new ys(az7Var, (byte) 6));
                        az7Var.s1.a(yy7Var, que.o(-1, 48));
                        i++;
                    } else {
                        return;
                    }
                }
        }
    }
}
