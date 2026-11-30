package defpackage;

import java.io.File;
import org.telegram.messenger.Utilities;
public final class ln5 implements Runnable {
    public final byte a;
    public final ho5 b;
    public final String c;

    public ln5(ho5 ho5Var, String str, byte b) {
        this.a = b;
        this.b = ho5Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        ho5 ho5Var = this.b;
        switch (b) {
            case 0:
                vn5 vn5Var = (vn5) ho5Var.g.get(str);
                if (vn5Var != null) {
                    co5 co5Var = vn5Var.t;
                    if (co5Var != null) {
                        co5 co5Var2 = new co5(ho5Var, co5Var.a, co5Var.c);
                        vn5Var.t = co5Var2;
                        ho5Var.n.add(co5Var2);
                    }
                    ho5Var.Q(false);
                    return;
                }
                return;
            case 1:
                vn5 vn5Var2 = (vn5) ho5Var.g.get(str);
                if (vn5Var2 != null) {
                    un5 un5Var = vn5Var2.s;
                    if (un5Var != null) {
                        un5 un5Var2 = new un5(ho5Var, un5Var.a);
                        vn5Var2.s = un5Var2;
                        ho5Var.o.add(un5Var2);
                    }
                    ho5Var.P(false);
                    return;
                }
                return;
            case 2:
                vn5 vn5Var3 = (vn5) ho5Var.g.get(str);
                if (vn5Var3 != null) {
                    vn5Var3.c(null, null);
                    return;
                }
                return;
            case 3:
                ho5Var.w.remove(str);
                return;
            default:
                String x = ho5.x(str, "jpg");
                String str2 = Utilities.a(str) + "." + x;
                File file = new File(tc4.A(4), str2);
                if (!file.exists()) {
                    io5 g = io5.g(str);
                    vn5 vn5Var4 = new vn5(ho5Var);
                    vn5Var4.m = 1;
                    vn5Var4.d = Utilities.a(str);
                    vn5Var4.f = null;
                    vn5Var4.i = g;
                    vn5Var4.g = x;
                    vn5Var4.j = null;
                    byte b2 = g.p;
                    if (b2 != 0) {
                        vn5Var4.l = b2;
                    }
                    vn5Var4.e = str2;
                    ho5Var.g.put(str2, vn5Var4);
                    vn5Var4.q = new File(tc4.A(4), me4.o(Utilities.a(g.g), "_temp.jpg"));
                    vn5Var4.p = file;
                    un5 un5Var3 = new un5(ho5Var, vn5Var4);
                    vn5Var4.s = un5Var3;
                    ho5Var.o.add(un5Var3);
                    ho5Var.P(false);
                    return;
                }
                return;
        }
    }
}
