package defpackage;

import java.util.List;
import org.telegram.ui.ActionBar.e;
public final class a58 implements Runnable {
    public final byte a;
    public final y58 b;

    public a58(y58 y58Var, byte b) {
        this.a = b;
        this.b = y58Var;
    }

    @Override
    public final void run() {
        int d;
        byte b = this.a;
        y58 y58Var = this.b;
        switch (b) {
            case 0:
                b68 b68Var = y58Var.H0;
                if (b68Var != null) {
                    b68Var.invalidate();
                    return;
                }
                return;
            case 1:
                new lt8((e) new hw0(y58Var, (byte) 8), 14, true).show();
                return;
            case 2:
                b68 b68Var2 = y58Var.H0;
                if (b68Var2 != null) {
                    b68Var2.invalidate();
                    return;
                }
                return;
            case 3:
                y58Var.s0(false);
                return;
            default:
                boolean z = nf8.e(y58Var.l1).k;
                int i = 0;
                while (true) {
                    List list = m21.c;
                    if (i < list.size()) {
                        m21 m21Var = (m21) list.get(i);
                        if (z) {
                            d = m21Var.l();
                        } else {
                            d = m21Var.d();
                        }
                        String m = m21Var.m();
                        lb5 lb5Var = new lb5(y58Var, m21Var, d, (byte) 23);
                        w58 w58Var = new w58(y58Var, y58Var.getContext());
                        w58Var.setIcon(d);
                        w58Var.setText(m);
                        w58Var.setSelected(false);
                        w58Var.setOnClickListener(new hq6(lb5Var, (byte) 9));
                        w58Var.setOnLongClickListener(new ku(y58Var, (byte) 7));
                        y58Var.o1.a(w58Var, nqh.o(-1, 48));
                        i++;
                    } else {
                        return;
                    }
                }
        }
    }
}
