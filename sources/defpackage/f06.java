package defpackage;

import java.util.List;
public final class f06 implements Runnable {
    public final byte a;
    public final b16 b;

    public f06(b16 b16Var, byte b) {
        this.a = b;
        this.b = b16Var;
    }

    @Override
    public final void run() {
        int d;
        byte b = this.a;
        b16 b16Var = this.b;
        switch (b) {
            case 0:
                frb frbVar = b16Var.Q0;
                if (frbVar != null) {
                    b16Var.Q0 = null;
                    b16Var.removeView(frbVar);
                    return;
                }
                return;
            case 1:
                if (b16Var.u0 != null) {
                    b16Var.w0.postRunnable(new f06(b16Var, (byte) 4), 200L);
                    return;
                }
                return;
            case 2:
                k08 k08Var = b16Var.b1;
                if (k08Var != null) {
                    k08Var.invalidate();
                    return;
                }
                return;
            case 3:
                k08 k08Var2 = b16Var.b1;
                if (k08Var2 != null) {
                    k08Var2.invalidate();
                    return;
                }
                return;
            case 4:
                b16Var.k0();
                return;
            default:
                boolean z = fa8.e(b16Var.F1).k;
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
                        m85 m85Var = new m85(b16Var, v01Var, d, (byte) 3);
                        z06 z06Var = new z06(b16Var, b16Var.getContext());
                        z06Var.setIcon(d);
                        z06Var.setText(m);
                        z06Var.setSelected(false);
                        z06Var.setOnClickListener(new uc5(m85Var, (byte) 15));
                        z06Var.setOnLongClickListener(new ys(b16Var, (byte) 5));
                        b16Var.I1.a(z06Var, rwe.o(-1, 48));
                        i++;
                    } else {
                        return;
                    }
                }
        }
    }
}
