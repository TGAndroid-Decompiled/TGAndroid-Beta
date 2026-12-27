package defpackage;

import java.util.List;
import org.telegram.ui.ActionBar.e;
public final class uc8 implements Runnable {
    public final byte a;
    public final sd8 b;

    public uc8(sd8 sd8Var, byte b) {
        this.a = b;
        this.b = sd8Var;
    }

    @Override
    public final void run() {
        int d;
        byte b = this.a;
        sd8 sd8Var = this.b;
        switch (b) {
            case 0:
                vd8 vd8Var = sd8Var.H0;
                if (vd8Var != null) {
                    vd8Var.invalidate();
                    return;
                }
                return;
            case 1:
                new w19((e) new hx0(sd8Var, (byte) 8), 14, true).show();
                return;
            case 2:
                vd8 vd8Var2 = sd8Var.H0;
                if (vd8Var2 != null) {
                    vd8Var2.invalidate();
                    return;
                }
                return;
            case 3:
                sd8Var.s0(false);
                return;
            default:
                boolean z = rn8.e(sd8Var.l1).k;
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
                        pf5 pf5Var = new pf5(sd8Var, o31Var, d, (byte) 23);
                        qd8 qd8Var = new qd8(sd8Var, sd8Var.getContext());
                        qd8Var.setIcon(d);
                        qd8Var.setText(m);
                        qd8Var.setSelected(false);
                        qd8Var.setOnClickListener(new pw6(pf5Var, (byte) 9));
                        qd8Var.setOnLongClickListener(new yu(sd8Var, (byte) 7));
                        sd8Var.o1.a(qd8Var, tzg.o(-1, 48));
                        i++;
                    } else {
                        return;
                    }
                }
        }
    }
}
