package defpackage;

import java.util.List;
public final class cz5 implements Runnable {
    public final byte a;
    public final yz5 b;

    public cz5(yz5 yz5Var, byte b) {
        this.a = b;
        this.b = yz5Var;
    }

    @Override
    public final void run() {
        int d;
        byte b = this.a;
        yz5 yz5Var = this.b;
        switch (b) {
            case 0:
                xpb xpbVar = yz5Var.K0;
                if (xpbVar != null) {
                    yz5Var.K0 = null;
                    yz5Var.removeView(xpbVar);
                    return;
                }
                return;
            case 1:
                if (yz5Var.o0 != null) {
                    yz5Var.q0.postRunnable(new cz5(yz5Var, (byte) 4), 200L);
                    return;
                }
                return;
            case 2:
                dz7 dz7Var = yz5Var.V0;
                if (dz7Var != null) {
                    dz7Var.invalidate();
                    return;
                }
                return;
            case 3:
                dz7 dz7Var2 = yz5Var.V0;
                if (dz7Var2 != null) {
                    dz7Var2.invalidate();
                    return;
                }
                return;
            case 4:
                yz5Var.k0();
                return;
            default:
                boolean z = y88.e(yz5Var.z1).k;
                int i = 0;
                while (true) {
                    List list = v01.c;
                    if (i < list.size()) {
                        v01 v01Var = (v01) list.get(i);
                        if (z) {
                            d = v01Var.l();
                        } else {
                            d = v01Var.d();
                        }
                        String m = v01Var.m();
                        i75 i75Var = new i75(yz5Var, v01Var, d, (byte) 3);
                        wz5 wz5Var = new wz5(yz5Var, yz5Var.getContext());
                        wz5Var.setIcon(d);
                        wz5Var.setText(m);
                        wz5Var.setSelected(false);
                        wz5Var.setOnClickListener(new qb5(i75Var, (byte) 15));
                        wz5Var.setOnLongClickListener(new ys(yz5Var, (byte) 5));
                        yz5Var.C1.a(wz5Var, que.o(-1, 48));
                        i++;
                    } else {
                        return;
                    }
                }
        }
    }
}
