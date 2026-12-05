package defpackage;

import java.util.List;
import org.telegram.ui.ActionBar.e;
public final class m28 implements Runnable {
    public final byte a;
    public final j38 b;

    public m28(j38 j38Var, byte b) {
        this.a = b;
        this.b = j38Var;
    }

    @Override
    public final void run() {
        int d;
        byte b = this.a;
        j38 j38Var = this.b;
        switch (b) {
            case 0:
                m38 m38Var = j38Var.X0;
                if (m38Var != null) {
                    m38Var.invalidate();
                    return;
                }
                return;
            case 1:
                new mr8((e) new pv0(j38Var, (byte) 8), 14, true).show();
                return;
            case 2:
                m38 m38Var2 = j38Var.X0;
                if (m38Var2 != null) {
                    m38Var2.invalidate();
                    return;
                }
                return;
            case 3:
                j38Var.A0(false);
                return;
            default:
                boolean z = id8.e(j38Var.z1).k;
                int i = 0;
                while (true) {
                    List list = t11.c;
                    if (i < list.size()) {
                        t11 t11Var = (t11) list.get(i);
                        if (z) {
                            d = t11Var.l();
                        } else {
                            d = t11Var.d();
                        }
                        String m = t11Var.m();
                        na5 na5Var = new na5(j38Var, t11Var, d, (byte) 21);
                        h38 h38Var = new h38(j38Var, j38Var.getContext());
                        h38Var.setIcon(d);
                        h38Var.setText(m);
                        h38Var.setSelected(false);
                        h38Var.setOnClickListener(new is7(na5Var, (byte) 3));
                        h38Var.setOnLongClickListener(new mt(j38Var, (byte) 6));
                        j38Var.C1.a(h38Var, j0f.o(-1, 48));
                        i++;
                    } else {
                        return;
                    }
                }
        }
    }
}
