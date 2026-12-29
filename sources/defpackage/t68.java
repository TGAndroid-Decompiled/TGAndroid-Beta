package defpackage;

import java.util.List;
import org.telegram.ui.ActionBar.e;
public final class t68 implements Runnable {
    public final byte a;
    public final q78 b;

    public t68(q78 q78Var, byte b) {
        this.a = b;
        this.b = q78Var;
    }

    @Override
    public final void run() {
        int d;
        byte b = this.a;
        q78 q78Var = this.b;
        switch (b) {
            case 0:
                t78 t78Var = q78Var.H0;
                if (t78Var != null) {
                    t78Var.invalidate();
                    return;
                }
                return;
            case 1:
                new dv8((e) new hw0(q78Var, (byte) 8), 14, true).show();
                return;
            case 2:
                t78 t78Var2 = q78Var.H0;
                if (t78Var2 != null) {
                    t78Var2.invalidate();
                    return;
                }
                return;
            case 3:
                q78Var.s0(false);
                return;
            default:
                boolean z = fh8.e(q78Var.l1).k;
                int i = 0;
                while (true) {
                    List list = n21.c;
                    if (i < list.size()) {
                        n21 n21Var = (n21) list.get(i);
                        if (z) {
                            d = n21Var.l();
                        } else {
                            d = n21Var.d();
                        }
                        String m = n21Var.m();
                        nb5 nb5Var = new nb5(q78Var, n21Var, d, (byte) 23);
                        o78 o78Var = new o78(q78Var, q78Var.getContext());
                        o78Var.setIcon(d);
                        o78Var.setText(m);
                        o78Var.setSelected(false);
                        o78Var.setOnClickListener(new cr6(nb5Var, (byte) 9));
                        o78Var.setOnLongClickListener(new ku(q78Var, (byte) 7));
                        q78Var.o1.a(o78Var, euh.o(-1, 48));
                        i++;
                    } else {
                        return;
                    }
                }
        }
    }
}
