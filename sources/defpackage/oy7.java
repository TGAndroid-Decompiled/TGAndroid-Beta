package defpackage;

import java.util.List;
import org.telegram.ui.ActionBar.e;
public final class oy7 implements Runnable {
    public final byte a;
    public final mz7 b;

    public oy7(mz7 mz7Var, byte b) {
        this.a = b;
        this.b = mz7Var;
    }

    @Override
    public final void run() {
        int d;
        byte b = this.a;
        mz7 mz7Var = this.b;
        switch (b) {
            case 0:
                pz7 pz7Var = mz7Var.T0;
                if (pz7Var != null) {
                    pz7Var.invalidate();
                    return;
                }
                return;
            case 1:
                new jn8((e) new qv0(mz7Var, (byte) 8), 14, true).show();
                return;
            case 2:
                pz7 pz7Var2 = mz7Var.T0;
                if (pz7Var2 != null) {
                    pz7Var2.invalidate();
                    return;
                }
                return;
            case 3:
                mz7Var.y0(false);
                return;
            default:
                boolean z = j98.e(mz7Var.v1).k;
                int i = 0;
                while (true) {
                    List list = u11.c;
                    if (i < list.size()) {
                        u11 u11Var = (u11) list.get(i);
                        if (z) {
                            d = u11Var.l();
                        } else {
                            d = u11Var.d();
                        }
                        String m = u11Var.m();
                        d85 d85Var = new d85(mz7Var, u11Var, d, (byte) 20);
                        kz7 kz7Var = new kz7(mz7Var, mz7Var.getContext());
                        kz7Var.setIcon(d);
                        kz7Var.setText(m);
                        kz7Var.setSelected(false);
                        kz7Var.setOnClickListener(new b97(d85Var, (byte) 4));
                        kz7Var.setOnLongClickListener(new zt(mz7Var, (byte) 6));
                        mz7Var.y1.a(kz7Var, dve.o(-1, 48));
                        i++;
                    } else {
                        return;
                    }
                }
        }
    }
}
