package defpackage;

import java.io.File;
import org.telegram.messenger.Utilities;
public final class ts5 implements Runnable {
    public final byte a;
    public final pt5 b;
    public final String c;

    public ts5(pt5 pt5Var, String str, byte b) {
        this.a = b;
        this.b = pt5Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        pt5 pt5Var = this.b;
        switch (b) {
            case 0:
                dt5 dt5Var = (dt5) pt5Var.g.get(str);
                if (dt5Var != null) {
                    kt5 kt5Var = dt5Var.t;
                    if (kt5Var != null) {
                        kt5 kt5Var2 = new kt5(pt5Var, kt5Var.a, kt5Var.c);
                        dt5Var.t = kt5Var2;
                        pt5Var.n.add(kt5Var2);
                    }
                    pt5Var.R(false);
                    return;
                }
                return;
            case 1:
                dt5 dt5Var2 = (dt5) pt5Var.g.get(str);
                if (dt5Var2 != null) {
                    ct5 ct5Var = dt5Var2.s;
                    if (ct5Var != null) {
                        ct5 ct5Var2 = new ct5(pt5Var, ct5Var.a);
                        dt5Var2.s = ct5Var2;
                        pt5Var.o.add(ct5Var2);
                    }
                    pt5Var.Q(false);
                    return;
                }
                return;
            case 2:
                dt5 dt5Var3 = (dt5) pt5Var.g.get(str);
                if (dt5Var3 != null) {
                    dt5Var3.c(null, null);
                    return;
                }
                return;
            case 3:
                pt5Var.w.remove(str);
                return;
            default:
                String x = pt5.x(str, "jpg");
                String str2 = Utilities.a(str) + "." + x;
                File file = new File(uf4.A(4), str2);
                if (!file.exists()) {
                    qt5 g = qt5.g(str);
                    dt5 dt5Var4 = new dt5(pt5Var);
                    dt5Var4.m = 1;
                    dt5Var4.d = Utilities.a(str);
                    dt5Var4.f = null;
                    dt5Var4.i = g;
                    dt5Var4.g = x;
                    dt5Var4.j = null;
                    byte b2 = g.p;
                    if (b2 != 0) {
                        dt5Var4.l = b2;
                    }
                    dt5Var4.e = str2;
                    pt5Var.g.put(str2, dt5Var4);
                    dt5Var4.q = new File(uf4.A(4), go4.o(Utilities.a(g.g), "_temp.jpg"));
                    dt5Var4.p = file;
                    ct5 ct5Var3 = new ct5(pt5Var, dt5Var4);
                    dt5Var4.s = ct5Var3;
                    pt5Var.o.add(ct5Var3);
                    pt5Var.Q(false);
                    return;
                }
                return;
        }
    }
}
