package defpackage;

import java.util.List;
import org.telegram.ui.ActionBar.e;
public final class u48 implements Runnable {
    public final byte a;
    public final r58 b;

    public u48(r58 r58Var, byte b) {
        this.a = b;
        this.b = r58Var;
    }

    @Override
    public final void run() {
        int d;
        byte b = this.a;
        r58 r58Var = this.b;
        switch (b) {
            case 0:
                u58 u58Var = r58Var.E0;
                if (u58Var != null) {
                    u58Var.invalidate();
                    return;
                }
                return;
            case 1:
                new rt8((e) new zv0(r58Var, (byte) 8), 14, true).show();
                return;
            case 2:
                u58 u58Var2 = r58Var.E0;
                if (u58Var2 != null) {
                    u58Var2.invalidate();
                    return;
                }
                return;
            case 3:
                r58Var.s0(false);
                return;
            default:
                boolean z = qf8.e(r58Var.g1).k;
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
                        vc5 vc5Var = new vc5(r58Var, d21Var, d, (byte) 24);
                        p58 p58Var = new p58(r58Var, r58Var.getContext());
                        p58Var.setIcon(d);
                        p58Var.setText(m);
                        p58Var.setSelected(false);
                        p58Var.setOnClickListener(new dc7(vc5Var, (byte) 6));
                        p58Var.setOnLongClickListener(new yt(r58Var, (byte) 6));
                        r58Var.j1.a(p58Var, h3f.o(-1, 48));
                        i++;
                    } else {
                        return;
                    }
                }
        }
    }
}
