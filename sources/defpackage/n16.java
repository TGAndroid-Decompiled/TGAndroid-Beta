package defpackage;

import java.util.List;
public final class n16 implements Runnable {
    public final byte a;
    public final j26 b;

    public n16(j26 j26Var, byte b) {
        this.a = b;
        this.b = j26Var;
    }

    @Override
    public final void run() {
        int d;
        byte b = this.a;
        j26 j26Var = this.b;
        switch (b) {
            case 0:
                jue jueVar = j26Var.E0;
                if (jueVar != null) {
                    j26Var.E0 = null;
                    j26Var.removeView(jueVar);
                    return;
                }
                return;
            case 1:
                if (j26Var.i0 != null) {
                    j26Var.k0.postRunnable(new n16(j26Var, (byte) 4), 200L);
                    return;
                }
                return;
            case 2:
                j38 j38Var = j26Var.P0;
                if (j38Var != null) {
                    j38Var.invalidate();
                    return;
                }
                return;
            case 3:
                j38 j38Var2 = j26Var.P0;
                if (j38Var2 != null) {
                    j38Var2.invalidate();
                    return;
                }
                return;
            case 4:
                j26Var.e0();
                return;
            default:
                boolean z = jc8.e(j26Var.u1).k;
                int i = 0;
                while (true) {
                    List list = b21.c;
                    if (i < list.size()) {
                        b21 b21Var = (b21) list.get(i);
                        if (z) {
                            d = b21Var.l();
                        } else {
                            d = b21Var.d();
                        }
                        String m = b21Var.m();
                        t85 t85Var = new t85(j26Var, b21Var, d, (byte) 4);
                        h26 h26Var = new h26(j26Var, j26Var.getContext());
                        h26Var.setIcon(d);
                        h26Var.setText(m);
                        h26Var.setSelected(false);
                        h26Var.setOnClickListener(new c15(t85Var, (byte) 21));
                        h26Var.setOnLongClickListener(new lu(j26Var, (byte) 6));
                        j26Var.x1.a(h26Var, g2i.o(-1, 48));
                        i++;
                    } else {
                        return;
                    }
                }
        }
    }
}
