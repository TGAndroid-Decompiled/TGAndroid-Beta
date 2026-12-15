package defpackage;

import java.util.List;
import org.telegram.ui.ActionBar.e;
public final class r48 implements Runnable {
    public final byte a;
    public final o58 b;

    public r48(o58 o58Var, byte b) {
        this.a = b;
        this.b = o58Var;
    }

    @Override
    public final void run() {
        int d;
        byte b = this.a;
        o58 o58Var = this.b;
        switch (b) {
            case 0:
                r58 r58Var = o58Var.E0;
                if (r58Var != null) {
                    r58Var.invalidate();
                    return;
                }
                return;
            case 1:
                new ot8((e) new zv0(o58Var, (byte) 8), 14, true).show();
                return;
            case 2:
                r58 r58Var2 = o58Var.E0;
                if (r58Var2 != null) {
                    r58Var2.invalidate();
                    return;
                }
                return;
            case 3:
                o58Var.s0(false);
                return;
            default:
                boolean z = nf8.e(o58Var.g1).k;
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
                        tc5 tc5Var = new tc5(o58Var, d21Var, d, (byte) 23);
                        m58 m58Var = new m58(o58Var, o58Var.getContext());
                        m58Var.setIcon(d);
                        m58Var.setText(m);
                        m58Var.setSelected(false);
                        m58Var.setOnClickListener(new zb7(tc5Var, (byte) 6));
                        m58Var.setOnLongClickListener(new yt(o58Var, (byte) 6));
                        o58Var.j1.a(m58Var, x2f.o(-1, 48));
                        i++;
                    } else {
                        return;
                    }
                }
        }
    }
}
