package defpackage;

import java.io.File;
import org.telegram.messenger.Utilities;
public final class hq5 implements Runnable {
    public final byte a;
    public final dr5 b;
    public final String c;

    public hq5(dr5 dr5Var, String str, byte b) {
        this.a = b;
        this.b = dr5Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        dr5 dr5Var = this.b;
        switch (b) {
            case 0:
                rq5 rq5Var = (rq5) dr5Var.g.get(str);
                if (rq5Var != null) {
                    yq5 yq5Var = rq5Var.t;
                    if (yq5Var != null) {
                        yq5 yq5Var2 = new yq5(dr5Var, yq5Var.a, yq5Var.c);
                        rq5Var.t = yq5Var2;
                        dr5Var.n.add(yq5Var2);
                    }
                    dr5Var.R(false);
                    return;
                }
                return;
            case 1:
                rq5 rq5Var2 = (rq5) dr5Var.g.get(str);
                if (rq5Var2 != null) {
                    qq5 qq5Var = rq5Var2.s;
                    if (qq5Var != null) {
                        qq5 qq5Var2 = new qq5(dr5Var, qq5Var.a);
                        rq5Var2.s = qq5Var2;
                        dr5Var.o.add(qq5Var2);
                    }
                    dr5Var.Q(false);
                    return;
                }
                return;
            case 2:
                rq5 rq5Var3 = (rq5) dr5Var.g.get(str);
                if (rq5Var3 != null) {
                    rq5Var3.c(null, null);
                    return;
                }
                return;
            case 3:
                dr5Var.w.remove(str);
                return;
            default:
                String x = dr5.x(str, "jpg");
                String str2 = Utilities.a(str) + "." + x;
                File file = new File(qe4.A(4), str2);
                if (!file.exists()) {
                    er5 g = er5.g(str);
                    rq5 rq5Var4 = new rq5(dr5Var);
                    rq5Var4.m = 1;
                    rq5Var4.d = Utilities.a(str);
                    rq5Var4.f = null;
                    rq5Var4.i = g;
                    rq5Var4.g = x;
                    rq5Var4.j = null;
                    byte b2 = g.p;
                    if (b2 != 0) {
                        rq5Var4.l = b2;
                    }
                    rq5Var4.e = str2;
                    dr5Var.g.put(str2, rq5Var4);
                    rq5Var4.q = new File(qe4.A(4), en4.o(Utilities.a(g.g), "_temp.jpg"));
                    rq5Var4.p = file;
                    qq5 qq5Var3 = new qq5(dr5Var, rq5Var4);
                    rq5Var4.s = qq5Var3;
                    dr5Var.o.add(qq5Var3);
                    dr5Var.Q(false);
                    return;
                }
                return;
        }
    }
}
