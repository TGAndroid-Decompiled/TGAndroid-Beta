package defpackage;

import java.util.List;
import org.telegram.ui.ActionBar.e;
public final class v48 implements Runnable {
    public final byte a;
    public final s58 b;

    public v48(s58 s58Var, byte b) {
        this.a = b;
        this.b = s58Var;
    }

    @Override
    public final void run() {
        int d;
        byte b = this.a;
        s58 s58Var = this.b;
        switch (b) {
            case 0:
                v58 v58Var = s58Var.E0;
                if (v58Var != null) {
                    v58Var.invalidate();
                    return;
                }
                return;
            case 1:
                new st8((e) new zv0(s58Var, (byte) 8), 14, true).show();
                return;
            case 2:
                v58 v58Var2 = s58Var.E0;
                if (v58Var2 != null) {
                    v58Var2.invalidate();
                    return;
                }
                return;
            case 3:
                s58Var.s0(false);
                return;
            default:
                boolean z = rf8.e(s58Var.g1).k;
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
                        wc5 wc5Var = new wc5(s58Var, d21Var, d, (byte) 24);
                        q58 q58Var = new q58(s58Var, s58Var.getContext());
                        q58Var.setIcon(d);
                        q58Var.setText(m);
                        q58Var.setSelected(false);
                        q58Var.setOnClickListener(new ec7(wc5Var, (byte) 6));
                        q58Var.setOnLongClickListener(new yt(s58Var, (byte) 6));
                        s58Var.j1.a(q58Var, j3f.o(-1, 48));
                        i++;
                    } else {
                        return;
                    }
                }
        }
    }
}
