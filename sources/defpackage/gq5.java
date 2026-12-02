package defpackage;

import java.io.File;
import org.telegram.messenger.Utilities;
public final class gq5 implements Runnable {
    public final byte a;
    public final cr5 b;
    public final String c;

    public gq5(cr5 cr5Var, String str, byte b) {
        this.a = b;
        this.b = cr5Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        cr5 cr5Var = this.b;
        switch (b) {
            case 0:
                qq5 qq5Var = (qq5) cr5Var.g.get(str);
                if (qq5Var != null) {
                    xq5 xq5Var = qq5Var.t;
                    if (xq5Var != null) {
                        xq5 xq5Var2 = new xq5(cr5Var, xq5Var.a, xq5Var.c);
                        qq5Var.t = xq5Var2;
                        cr5Var.n.add(xq5Var2);
                    }
                    cr5Var.R(false);
                    return;
                }
                return;
            case 1:
                qq5 qq5Var2 = (qq5) cr5Var.g.get(str);
                if (qq5Var2 != null) {
                    pq5 pq5Var = qq5Var2.s;
                    if (pq5Var != null) {
                        pq5 pq5Var2 = new pq5(cr5Var, pq5Var.a);
                        qq5Var2.s = pq5Var2;
                        cr5Var.o.add(pq5Var2);
                    }
                    cr5Var.Q(false);
                    return;
                }
                return;
            case 2:
                qq5 qq5Var3 = (qq5) cr5Var.g.get(str);
                if (qq5Var3 != null) {
                    qq5Var3.c(null, null);
                    return;
                }
                return;
            case 3:
                cr5Var.w.remove(str);
                return;
            default:
                String x = cr5.x(str, "jpg");
                String str2 = Utilities.a(str) + "." + x;
                File file = new File(qe4.A(4), str2);
                if (!file.exists()) {
                    dr5 g = dr5.g(str);
                    qq5 qq5Var4 = new qq5(cr5Var);
                    qq5Var4.m = 1;
                    qq5Var4.d = Utilities.a(str);
                    qq5Var4.f = null;
                    qq5Var4.i = g;
                    qq5Var4.g = x;
                    qq5Var4.j = null;
                    byte b2 = g.p;
                    if (b2 != 0) {
                        qq5Var4.l = b2;
                    }
                    qq5Var4.e = str2;
                    cr5Var.g.put(str2, qq5Var4);
                    qq5Var4.q = new File(qe4.A(4), jg4.o(Utilities.a(g.g), "_temp.jpg"));
                    qq5Var4.p = file;
                    pq5 pq5Var3 = new pq5(cr5Var, qq5Var4);
                    qq5Var4.s = pq5Var3;
                    cr5Var.o.add(pq5Var3);
                    cr5Var.Q(false);
                    return;
                }
                return;
        }
    }
}
