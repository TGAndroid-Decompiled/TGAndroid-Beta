package defpackage;

import java.util.List;
import org.telegram.ui.ActionBar.e;
public final class m68 implements Runnable {
    public final byte a;
    public final l78 b;

    public m68(l78 l78Var, byte b) {
        this.a = b;
        this.b = l78Var;
    }

    @Override
    public final void run() {
        int d;
        byte b = this.a;
        l78 l78Var = this.b;
        switch (b) {
            case 0:
                o78 o78Var = l78Var.E0;
                if (o78Var != null) {
                    o78Var.invalidate();
                    return;
                }
                return;
            case 1:
                new lv8((e) new vv0(l78Var, (byte) 8), 14, true).show();
                return;
            case 2:
                o78 o78Var2 = l78Var.E0;
                if (o78Var2 != null) {
                    o78Var2.invalidate();
                    return;
                }
                return;
            case 3:
                l78Var.s0(false);
                return;
            default:
                boolean z = hh8.e(l78Var.i1).k;
                int i = 0;
                while (true) {
                    List list = a21.c;
                    if (i < list.size()) {
                        a21 a21Var = (a21) list.get(i);
                        if (z) {
                            d = a21Var.l();
                        } else {
                            d = a21Var.d();
                        }
                        String m = a21Var.m();
                        ga5 ga5Var = new ga5(l78Var, a21Var, d, (byte) 23);
                        j78 j78Var = new j78(l78Var, l78Var.getContext());
                        j78Var.setIcon(d);
                        j78Var.setText(m);
                        j78Var.setSelected(false);
                        j78Var.setOnClickListener(new v17(ga5Var, (byte) 7));
                        j78Var.setOnLongClickListener(new yt(l78Var, (byte) 6));
                        l78Var.l1.a(j78Var, n6f.o(-1, 48));
                        i++;
                    } else {
                        return;
                    }
                }
        }
    }
}
