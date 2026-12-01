package defpackage;

import java.io.File;
import org.telegram.messenger.Utilities;
public final class lp5 implements Runnable {
    public final byte a;
    public final hq5 b;
    public final String c;

    public lp5(hq5 hq5Var, String str, byte b) {
        this.a = b;
        this.b = hq5Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        hq5 hq5Var = this.b;
        switch (b) {
            case 0:
                vp5 vp5Var = (vp5) hq5Var.g.get(str);
                if (vp5Var != null) {
                    cq5 cq5Var = vp5Var.t;
                    if (cq5Var != null) {
                        cq5 cq5Var2 = new cq5(hq5Var, cq5Var.a, cq5Var.c);
                        vp5Var.t = cq5Var2;
                        hq5Var.n.add(cq5Var2);
                    }
                    hq5Var.Q(false);
                    return;
                }
                return;
            case 1:
                vp5 vp5Var2 = (vp5) hq5Var.g.get(str);
                if (vp5Var2 != null) {
                    up5 up5Var = vp5Var2.s;
                    if (up5Var != null) {
                        up5 up5Var2 = new up5(hq5Var, up5Var.a);
                        vp5Var2.s = up5Var2;
                        hq5Var.o.add(up5Var2);
                    }
                    hq5Var.P(false);
                    return;
                }
                return;
            case 2:
                vp5 vp5Var3 = (vp5) hq5Var.g.get(str);
                if (vp5Var3 != null) {
                    vp5Var3.c(null, null);
                    return;
                }
                return;
            case 3:
                hq5Var.w.remove(str);
                return;
            default:
                String x = hq5.x(str, "jpg");
                String str2 = Utilities.a(str) + "." + x;
                File file = new File(ud4.A(4), str2);
                if (!file.exists()) {
                    iq5 g = iq5.g(str);
                    vp5 vp5Var4 = new vp5(hq5Var);
                    vp5Var4.m = 1;
                    vp5Var4.d = Utilities.a(str);
                    vp5Var4.f = null;
                    vp5Var4.i = g;
                    vp5Var4.g = x;
                    vp5Var4.j = null;
                    byte b2 = g.p;
                    if (b2 != 0) {
                        vp5Var4.l = b2;
                    }
                    vp5Var4.e = str2;
                    hq5Var.g.put(str2, vp5Var4);
                    vp5Var4.q = new File(ud4.A(4), nf4.p(Utilities.a(g.g), "_temp.jpg"));
                    vp5Var4.p = file;
                    up5 up5Var3 = new up5(hq5Var, vp5Var4);
                    vp5Var4.s = up5Var3;
                    hq5Var.o.add(up5Var3);
                    hq5Var.P(false);
                    return;
                }
                return;
        }
    }
}
