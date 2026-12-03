package defpackage;

import java.util.List;
import org.telegram.ui.ActionBar.e;
public final class e18 implements Runnable {
    public final byte a;
    public final b28 b;

    public e18(b28 b28Var, byte b) {
        this.a = b;
        this.b = b28Var;
    }

    @Override
    public final void run() {
        int d;
        byte b = this.a;
        b28 b28Var = this.b;
        switch (b) {
            case 0:
                e28 e28Var = b28Var.X0;
                if (e28Var != null) {
                    e28Var.invalidate();
                    return;
                }
                return;
            case 1:
                new cq8((e) new ov0(b28Var, (byte) 8), 14, true).show();
                return;
            case 2:
                e28 e28Var2 = b28Var.X0;
                if (e28Var2 != null) {
                    e28Var2.invalidate();
                    return;
                }
                return;
            case 3:
                b28Var.A0(false);
                return;
            default:
                boolean z = zb8.e(b28Var.z1).k;
                int i = 0;
                while (true) {
                    List list = s11.c;
                    if (i < list.size()) {
                        s11 s11Var = (s11) list.get(i);
                        if (z) {
                            d = s11Var.l();
                        } else {
                            d = s11Var.d();
                        }
                        String m = s11Var.m();
                        da5 da5Var = new da5(b28Var, s11Var, d, (byte) 21);
                        z18 z18Var = new z18(b28Var, b28Var.getContext());
                        z18Var.setIcon(d);
                        z18Var.setText(m);
                        z18Var.setSelected(false);
                        z18Var.setOnClickListener(new nv7(da5Var, (byte) 2));
                        z18Var.setOnLongClickListener(new lt(b28Var, (byte) 6));
                        b28Var.C1.a(z18Var, sye.o(-1, 48));
                        i++;
                    } else {
                        return;
                    }
                }
        }
    }
}
