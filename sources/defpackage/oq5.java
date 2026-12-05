package defpackage;

import java.io.File;
import org.telegram.messenger.Utilities;
public final class oq5 implements Runnable {
    public final byte a;
    public final kr5 b;
    public final String c;

    public oq5(kr5 kr5Var, String str, byte b) {
        this.a = b;
        this.b = kr5Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        kr5 kr5Var = this.b;
        switch (b) {
            case 0:
                yq5 yq5Var = (yq5) kr5Var.g.get(str);
                if (yq5Var != null) {
                    fr5 fr5Var = yq5Var.t;
                    if (fr5Var != null) {
                        fr5 fr5Var2 = new fr5(kr5Var, fr5Var.a, fr5Var.c);
                        yq5Var.t = fr5Var2;
                        kr5Var.n.add(fr5Var2);
                    }
                    kr5Var.R(false);
                    return;
                }
                return;
            case 1:
                yq5 yq5Var2 = (yq5) kr5Var.g.get(str);
                if (yq5Var2 != null) {
                    xq5 xq5Var = yq5Var2.s;
                    if (xq5Var != null) {
                        xq5 xq5Var2 = new xq5(kr5Var, xq5Var.a);
                        yq5Var2.s = xq5Var2;
                        kr5Var.o.add(xq5Var2);
                    }
                    kr5Var.Q(false);
                    return;
                }
                return;
            case 2:
                yq5 yq5Var3 = (yq5) kr5Var.g.get(str);
                if (yq5Var3 != null) {
                    yq5Var3.c(null, null);
                    return;
                }
                return;
            case 3:
                kr5Var.w.remove(str);
                return;
            default:
                String x = kr5.x(str, "jpg");
                String str2 = Utilities.a(str) + "." + x;
                File file = new File(ze4.A(4), str2);
                if (!file.exists()) {
                    lr5 g = lr5.g(str);
                    yq5 yq5Var4 = new yq5(kr5Var);
                    yq5Var4.m = 1;
                    yq5Var4.d = Utilities.a(str);
                    yq5Var4.f = null;
                    yq5Var4.i = g;
                    yq5Var4.g = x;
                    yq5Var4.j = null;
                    byte b2 = g.p;
                    if (b2 != 0) {
                        yq5Var4.l = b2;
                    }
                    yq5Var4.e = str2;
                    kr5Var.g.put(str2, yq5Var4);
                    yq5Var4.q = new File(ze4.A(4), tg4.p(Utilities.a(g.g), "_temp.jpg"));
                    yq5Var4.p = file;
                    xq5 xq5Var3 = new xq5(kr5Var, yq5Var4);
                    yq5Var4.s = xq5Var3;
                    kr5Var.o.add(xq5Var3);
                    kr5Var.Q(false);
                    return;
                }
                return;
        }
    }
}
