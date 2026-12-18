package defpackage;

import java.io.File;
import org.telegram.messenger.Utilities;
public final class tx5 implements Runnable {
    public final byte a;
    public final py5 b;
    public final String c;

    public tx5(py5 py5Var, String str, byte b) {
        this.a = b;
        this.b = py5Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        py5 py5Var = this.b;
        switch (b) {
            case 0:
                dy5 dy5Var = (dy5) py5Var.g.get(str);
                if (dy5Var != null) {
                    ky5 ky5Var = dy5Var.t;
                    if (ky5Var != null) {
                        ky5 ky5Var2 = new ky5(py5Var, ky5Var.a, ky5Var.c);
                        dy5Var.t = ky5Var2;
                        py5Var.n.add(ky5Var2);
                    }
                    py5Var.R(false);
                    return;
                }
                return;
            case 1:
                dy5 dy5Var2 = (dy5) py5Var.g.get(str);
                if (dy5Var2 != null) {
                    cy5 cy5Var = dy5Var2.s;
                    if (cy5Var != null) {
                        cy5 cy5Var2 = new cy5(py5Var, cy5Var.a);
                        dy5Var2.s = cy5Var2;
                        py5Var.o.add(cy5Var2);
                    }
                    py5Var.Q(false);
                    return;
                }
                return;
            case 2:
                dy5 dy5Var3 = (dy5) py5Var.g.get(str);
                if (dy5Var3 != null) {
                    dy5Var3.c(null, null);
                    return;
                }
                return;
            case 3:
                py5Var.w.remove(str);
                return;
            default:
                String x = py5.x(str, "jpg");
                String str2 = Utilities.a(str) + "." + x;
                File file = new File(kj4.A(4), str2);
                if (!file.exists()) {
                    qy5 g = qy5.g(str);
                    dy5 dy5Var4 = new dy5(py5Var);
                    dy5Var4.m = 1;
                    dy5Var4.d = Utilities.a(str);
                    dy5Var4.f = null;
                    dy5Var4.i = g;
                    dy5Var4.g = x;
                    dy5Var4.j = null;
                    byte b2 = g.p;
                    if (b2 != 0) {
                        dy5Var4.l = b2;
                    }
                    dy5Var4.e = str2;
                    py5Var.g.put(str2, dy5Var4);
                    dy5Var4.q = new File(kj4.A(4), nk4.q(Utilities.a(g.g), "_temp.jpg"));
                    dy5Var4.p = file;
                    cy5 cy5Var3 = new cy5(py5Var, dy5Var4);
                    dy5Var4.s = cy5Var3;
                    py5Var.o.add(cy5Var3);
                    py5Var.Q(false);
                    return;
                }
                return;
        }
    }
}
