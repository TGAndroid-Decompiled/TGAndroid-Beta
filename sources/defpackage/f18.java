package defpackage;

import java.util.List;
import org.telegram.ui.ActionBar.e;
public final class f18 implements Runnable {
    public final byte a;
    public final c28 b;

    public f18(c28 c28Var, byte b) {
        this.a = b;
        this.b = c28Var;
    }

    @Override
    public final void run() {
        int d;
        byte b = this.a;
        c28 c28Var = this.b;
        switch (b) {
            case 0:
                f28 f28Var = c28Var.X0;
                if (f28Var != null) {
                    f28Var.invalidate();
                    return;
                }
                return;
            case 1:
                new dq8((e) new pv0(c28Var, (byte) 8), 14, true).show();
                return;
            case 2:
                f28 f28Var2 = c28Var.X0;
                if (f28Var2 != null) {
                    f28Var2.invalidate();
                    return;
                }
                return;
            case 3:
                c28Var.A0(false);
                return;
            default:
                boolean z = ac8.e(c28Var.z1).k;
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
                        fa5 fa5Var = new fa5(c28Var, t11Var, d, (byte) 21);
                        a28 a28Var = new a28(c28Var, c28Var.getContext());
                        a28Var.setIcon(d);
                        a28Var.setText(m);
                        a28Var.setSelected(false);
                        a28Var.setOnClickListener(new ov7(fa5Var, (byte) 2));
                        a28Var.setOnLongClickListener(new mt(c28Var, (byte) 6));
                        c28Var.C1.a(a28Var, sye.o(-1, 48));
                        i++;
                    } else {
                        return;
                    }
                }
        }
    }
}
