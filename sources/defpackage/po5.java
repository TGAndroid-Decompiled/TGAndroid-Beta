package defpackage;

import java.io.File;
import org.telegram.messenger.Utilities;
public final class po5 implements Runnable {
    public final byte a;
    public final lp5 b;
    public final String c;

    public po5(lp5 lp5Var, String str, byte b) {
        this.a = b;
        this.b = lp5Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        lp5 lp5Var = this.b;
        switch (b) {
            case 0:
                zo5 zo5Var = (zo5) lp5Var.g.get(str);
                if (zo5Var != null) {
                    gp5 gp5Var = zo5Var.t;
                    if (gp5Var != null) {
                        gp5 gp5Var2 = new gp5(lp5Var, gp5Var.a, gp5Var.c);
                        zo5Var.t = gp5Var2;
                        lp5Var.n.add(gp5Var2);
                    }
                    lp5Var.Q(false);
                    return;
                }
                return;
            case 1:
                zo5 zo5Var2 = (zo5) lp5Var.g.get(str);
                if (zo5Var2 != null) {
                    yo5 yo5Var = zo5Var2.s;
                    if (yo5Var != null) {
                        yo5 yo5Var2 = new yo5(lp5Var, yo5Var.a);
                        zo5Var2.s = yo5Var2;
                        lp5Var.o.add(yo5Var2);
                    }
                    lp5Var.P(false);
                    return;
                }
                return;
            case 2:
                zo5 zo5Var3 = (zo5) lp5Var.g.get(str);
                if (zo5Var3 != null) {
                    zo5Var3.c(null, null);
                    return;
                }
                return;
            case 3:
                lp5Var.w.remove(str);
                return;
            default:
                String x = lp5.x(str, "jpg");
                String str2 = Utilities.a(str) + "." + x;
                File file = new File(zc4.A(4), str2);
                if (!file.exists()) {
                    mp5 g = mp5.g(str);
                    zo5 zo5Var4 = new zo5(lp5Var);
                    zo5Var4.m = 1;
                    zo5Var4.d = Utilities.a(str);
                    zo5Var4.f = null;
                    zo5Var4.i = g;
                    zo5Var4.g = x;
                    zo5Var4.j = null;
                    byte b2 = g.p;
                    if (b2 != 0) {
                        zo5Var4.l = b2;
                    }
                    zo5Var4.e = str2;
                    lp5Var.g.put(str2, zo5Var4);
                    zo5Var4.q = new File(zc4.A(4), se4.p(Utilities.a(g.g), "_temp.jpg"));
                    zo5Var4.p = file;
                    yo5 yo5Var3 = new yo5(lp5Var, zo5Var4);
                    zo5Var4.s = yo5Var3;
                    lp5Var.o.add(yo5Var3);
                    lp5Var.P(false);
                    return;
                }
                return;
        }
    }
}
