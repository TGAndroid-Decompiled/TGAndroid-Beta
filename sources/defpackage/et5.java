package defpackage;

import java.io.File;
import org.telegram.messenger.Utilities;
public final class et5 implements Runnable {
    public final byte a;
    public final zt5 b;
    public final String c;

    public et5(zt5 zt5Var, String str, byte b) {
        this.a = b;
        this.b = zt5Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        zt5 zt5Var = this.b;
        switch (b) {
            case 0:
                nt5 nt5Var = (nt5) zt5Var.g.get(str);
                if (nt5Var != null) {
                    ut5 ut5Var = nt5Var.t;
                    if (ut5Var != null) {
                        ut5 ut5Var2 = new ut5(zt5Var, ut5Var.a, ut5Var.c);
                        nt5Var.t = ut5Var2;
                        zt5Var.n.add(ut5Var2);
                    }
                    zt5Var.R(false);
                    return;
                }
                return;
            case 1:
                nt5 nt5Var2 = (nt5) zt5Var.g.get(str);
                if (nt5Var2 != null) {
                    mt5 mt5Var = nt5Var2.s;
                    if (mt5Var != null) {
                        mt5 mt5Var2 = new mt5(zt5Var, mt5Var.a);
                        nt5Var2.s = mt5Var2;
                        zt5Var.o.add(mt5Var2);
                    }
                    zt5Var.Q(false);
                    return;
                }
                return;
            case 2:
                nt5 nt5Var3 = (nt5) zt5Var.g.get(str);
                if (nt5Var3 != null) {
                    nt5Var3.c(null, null);
                    return;
                }
                return;
            case 3:
                zt5Var.w.remove(str);
                return;
            default:
                String x = zt5.x(str, "jpg");
                String str2 = Utilities.a(str) + "." + x;
                File file = new File(pg4.B(4), str2);
                if (!file.exists()) {
                    au5 g = au5.g(str);
                    nt5 nt5Var4 = new nt5(zt5Var);
                    nt5Var4.m = 1;
                    nt5Var4.d = Utilities.a(str);
                    nt5Var4.f = null;
                    nt5Var4.i = g;
                    nt5Var4.g = x;
                    nt5Var4.j = null;
                    byte b2 = g.p;
                    if (b2 != 0) {
                        nt5Var4.l = b2;
                    }
                    nt5Var4.e = str2;
                    zt5Var.g.put(str2, nt5Var4);
                    nt5Var4.q = new File(pg4.B(4), sh4.q(Utilities.a(g.g), "_temp.jpg"));
                    nt5Var4.p = file;
                    mt5 mt5Var3 = new mt5(zt5Var, nt5Var4);
                    nt5Var4.s = mt5Var3;
                    zt5Var.o.add(mt5Var3);
                    zt5Var.Q(false);
                    return;
                }
                return;
        }
    }
}
