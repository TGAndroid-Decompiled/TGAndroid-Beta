package defpackage;

import java.util.List;
import org.telegram.ui.ActionBar.e;
public final class a48 implements Runnable {
    public final byte a;
    public final y48 b;

    public a48(y48 y48Var, byte b) {
        this.a = b;
        this.b = y48Var;
    }

    @Override
    public final void run() {
        int d;
        byte b = this.a;
        y48 y48Var = this.b;
        switch (b) {
            case 0:
                b58 b58Var = y48Var.D0;
                if (b58Var != null) {
                    b58Var.invalidate();
                    return;
                }
                return;
            case 1:
                new ys8((e) new zv0(y48Var, (byte) 8), 14, true).show();
                return;
            case 2:
                b58 b58Var2 = y48Var.D0;
                if (b58Var2 != null) {
                    b58Var2.invalidate();
                    return;
                }
                return;
            case 3:
                y48Var.s0(false);
                return;
            default:
                boolean z = ue8.e(y48Var.f1).k;
                int i = 0;
                while (true) {
                    List list = d21.c;
                    if (i < list.size()) {
                        d21 d21Var = (d21) list.get(i);
                        if (z) {
                            d = d21Var.l();
                        } else {
                            d = d21Var.d();
                        }
                        String m = d21Var.m();
                        yb5 yb5Var = new yb5(y48Var, d21Var, d, (byte) 23);
                        w48 w48Var = new w48(y48Var, y48Var.getContext());
                        w48Var.setIcon(d);
                        w48Var.setText(m);
                        w48Var.setSelected(false);
                        w48Var.setOnClickListener(new sc7(yb5Var, (byte) 5));
                        w48Var.setOnLongClickListener(new xt(y48Var, (byte) 6));
                        y48Var.i1.a(w48Var, k1f.o(-1, 48));
                        i++;
                    } else {
                        return;
                    }
                }
        }
    }
}
