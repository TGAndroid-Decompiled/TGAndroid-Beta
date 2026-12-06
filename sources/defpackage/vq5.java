package defpackage;

import java.io.File;
import org.telegram.messenger.Utilities;
public final class vq5 implements Runnable {
    public final byte a;
    public final rr5 b;
    public final String c;

    public vq5(rr5 rr5Var, String str, byte b) {
        this.a = b;
        this.b = rr5Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        rr5 rr5Var = this.b;
        switch (b) {
            case 0:
                fr5 fr5Var = (fr5) rr5Var.g.get(str);
                if (fr5Var != null) {
                    mr5 mr5Var = fr5Var.t;
                    if (mr5Var != null) {
                        mr5 mr5Var2 = new mr5(rr5Var, mr5Var.a, mr5Var.c);
                        fr5Var.t = mr5Var2;
                        rr5Var.n.add(mr5Var2);
                    }
                    rr5Var.R(false);
                    return;
                }
                return;
            case 1:
                fr5 fr5Var2 = (fr5) rr5Var.g.get(str);
                if (fr5Var2 != null) {
                    er5 er5Var = fr5Var2.s;
                    if (er5Var != null) {
                        er5 er5Var2 = new er5(rr5Var, er5Var.a);
                        fr5Var2.s = er5Var2;
                        rr5Var.o.add(er5Var2);
                    }
                    rr5Var.Q(false);
                    return;
                }
                return;
            case 2:
                fr5 fr5Var3 = (fr5) rr5Var.g.get(str);
                if (fr5Var3 != null) {
                    fr5Var3.c(null, null);
                    return;
                }
                return;
            case 3:
                rr5Var.w.remove(str);
                return;
            default:
                String x = rr5.x(str, "jpg");
                String str2 = Utilities.a(str) + "." + x;
                File file = new File(df4.A(4), str2);
                if (!file.exists()) {
                    sr5 g = sr5.g(str);
                    fr5 fr5Var4 = new fr5(rr5Var);
                    fr5Var4.m = 1;
                    fr5Var4.d = Utilities.a(str);
                    fr5Var4.f = null;
                    fr5Var4.i = g;
                    fr5Var4.g = x;
                    fr5Var4.j = null;
                    byte b2 = g.p;
                    if (b2 != 0) {
                        fr5Var4.l = b2;
                    }
                    fr5Var4.e = str2;
                    rr5Var.g.put(str2, fr5Var4);
                    fr5Var4.q = new File(df4.A(4), xg4.o(Utilities.a(g.g), "_temp.jpg"));
                    fr5Var4.p = file;
                    er5 er5Var3 = new er5(rr5Var, fr5Var4);
                    fr5Var4.s = er5Var3;
                    rr5Var.o.add(er5Var3);
                    rr5Var.Q(false);
                    return;
                }
                return;
        }
    }
}
