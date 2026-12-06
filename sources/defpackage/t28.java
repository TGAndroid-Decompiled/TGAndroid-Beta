package defpackage;

import java.util.List;
import org.telegram.ui.ActionBar.e;
public final class t28 implements Runnable {
    public final byte a;
    public final q38 b;

    public t28(q38 q38Var, byte b) {
        this.a = b;
        this.b = q38Var;
    }

    @Override
    public final void run() {
        int d;
        byte b = this.a;
        q38 q38Var = this.b;
        switch (b) {
            case 0:
                t38 t38Var = q38Var.D0;
                if (t38Var != null) {
                    t38Var.invalidate();
                    return;
                }
                return;
            case 1:
                new tr8((e) new uv0(q38Var, (byte) 8), 14, true).show();
                return;
            case 2:
                t38 t38Var2 = q38Var.D0;
                if (t38Var2 != null) {
                    t38Var2.invalidate();
                    return;
                }
                return;
            case 3:
                q38Var.s0(false);
                return;
            default:
                boolean z = pd8.e(q38Var.f1).k;
                int i = 0;
                while (true) {
                    List list = y11.c;
                    if (i < list.size()) {
                        y11 y11Var = (y11) list.get(i);
                        if (z) {
                            d = y11Var.l();
                        } else {
                            d = y11Var.d();
                        }
                        String m = y11Var.m();
                        ta5 ta5Var = new ta5(q38Var, y11Var, d, (byte) 21);
                        o38 o38Var = new o38(q38Var, q38Var.getContext());
                        o38Var.setIcon(d);
                        o38Var.setText(m);
                        o38Var.setSelected(false);
                        o38Var.setOnClickListener(new os7(ta5Var, (byte) 3));
                        o38Var.setOnLongClickListener(new rt(q38Var, (byte) 6));
                        q38Var.i1.a(o38Var, n0f.o(-1, 48));
                        i++;
                    } else {
                        return;
                    }
                }
        }
    }
}
