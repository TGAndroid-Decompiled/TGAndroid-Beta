package defpackage;

import java.util.List;
import org.telegram.ui.ActionBar.e;
public final class o38 implements Runnable {
    public final byte a;
    public final m48 b;

    public o38(m48 m48Var, byte b) {
        this.a = b;
        this.b = m48Var;
    }

    @Override
    public final void run() {
        int d;
        byte b = this.a;
        m48 m48Var = this.b;
        switch (b) {
            case 0:
                p48 p48Var = m48Var.D0;
                if (p48Var != null) {
                    p48Var.invalidate();
                    return;
                }
                return;
            case 1:
                new os8((e) new zv0(m48Var, (byte) 8), 14, true).show();
                return;
            case 2:
                p48 p48Var2 = m48Var.D0;
                if (p48Var2 != null) {
                    p48Var2.invalidate();
                    return;
                }
                return;
            case 3:
                m48Var.s0(false);
                return;
            default:
                boolean z = le8.e(m48Var.f1).k;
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
                        yb5 yb5Var = new yb5(m48Var, d21Var, d, (byte) 23);
                        k48 k48Var = new k48(m48Var, m48Var.getContext());
                        k48Var.setIcon(d);
                        k48Var.setText(m);
                        k48Var.setSelected(false);
                        k48Var.setOnClickListener(new fb7(yb5Var, (byte) 6));
                        k48Var.setOnLongClickListener(new xt(m48Var, (byte) 6));
                        m48Var.i1.a(k48Var, b1f.o(-1, 48));
                        i++;
                    } else {
                        return;
                    }
                }
        }
    }
}
