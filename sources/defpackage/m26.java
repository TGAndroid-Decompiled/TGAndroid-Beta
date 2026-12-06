package defpackage;

import java.util.List;
public final class m26 implements Runnable {
    public final byte a;
    public final i36 b;

    public m26(i36 i36Var, byte b) {
        this.a = b;
        this.b = i36Var;
    }

    @Override
    public final void run() {
        int d;
        byte b = this.a;
        i36 i36Var = this.b;
        switch (b) {
            case 0:
                avb avbVar = i36Var.A0;
                if (avbVar != null) {
                    i36Var.A0 = null;
                    i36Var.removeView(avbVar);
                    return;
                }
                return;
            case 1:
                if (i36Var.e0 != null) {
                    i36Var.g0.postRunnable(new m26(i36Var, (byte) 4), 200L);
                    return;
                }
                return;
            case 2:
                t38 t38Var = i36Var.L0;
                if (t38Var != null) {
                    t38Var.invalidate();
                    return;
                }
                return;
            case 3:
                t38 t38Var2 = i36Var.L0;
                if (t38Var2 != null) {
                    t38Var2.invalidate();
                    return;
                }
                return;
            case 4:
                i36Var.e0();
                return;
            default:
                boolean z = pd8.e(i36Var.p1).k;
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
                        ta5 ta5Var = new ta5(i36Var, y11Var, d, (byte) 3);
                        g36 g36Var = new g36(i36Var, i36Var.getContext());
                        g36Var.setIcon(d);
                        g36Var.setText(m);
                        g36Var.setSelected(false);
                        g36Var.setOnClickListener(new bf5(ta5Var, (byte) 15));
                        g36Var.setOnLongClickListener(new rt(i36Var, (byte) 5));
                        i36Var.s1.a(g36Var, n0f.o(-1, 48));
                        i++;
                    } else {
                        return;
                    }
                }
        }
    }
}
