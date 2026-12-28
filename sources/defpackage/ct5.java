package defpackage;

import java.io.File;
import org.telegram.messenger.Utilities;
public final class ct5 implements Runnable {
    public final byte a;
    public final xt5 b;
    public final String c;

    public ct5(xt5 xt5Var, String str, byte b) {
        this.a = b;
        this.b = xt5Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        xt5 xt5Var = this.b;
        switch (b) {
            case 0:
                lt5 lt5Var = (lt5) xt5Var.g.get(str);
                if (lt5Var != null) {
                    st5 st5Var = lt5Var.t;
                    if (st5Var != null) {
                        st5 st5Var2 = new st5(xt5Var, st5Var.a, st5Var.c);
                        lt5Var.t = st5Var2;
                        xt5Var.n.add(st5Var2);
                    }
                    xt5Var.R(false);
                    return;
                }
                return;
            case 1:
                lt5 lt5Var2 = (lt5) xt5Var.g.get(str);
                if (lt5Var2 != null) {
                    kt5 kt5Var = lt5Var2.s;
                    if (kt5Var != null) {
                        kt5 kt5Var2 = new kt5(xt5Var, kt5Var.a);
                        lt5Var2.s = kt5Var2;
                        xt5Var.o.add(kt5Var2);
                    }
                    xt5Var.Q(false);
                    return;
                }
                return;
            case 2:
                lt5 lt5Var3 = (lt5) xt5Var.g.get(str);
                if (lt5Var3 != null) {
                    lt5Var3.c(null, null);
                    return;
                }
                return;
            case 3:
                xt5Var.w.remove(str);
                return;
            default:
                String x = xt5.x(str, "jpg");
                String str2 = Utilities.a(str) + "." + x;
                File file = new File(og4.B(4), str2);
                if (!file.exists()) {
                    yt5 g = yt5.g(str);
                    lt5 lt5Var4 = new lt5(xt5Var);
                    lt5Var4.m = 1;
                    lt5Var4.d = Utilities.a(str);
                    lt5Var4.f = null;
                    lt5Var4.i = g;
                    lt5Var4.g = x;
                    lt5Var4.j = null;
                    byte b2 = g.p;
                    if (b2 != 0) {
                        lt5Var4.l = b2;
                    }
                    lt5Var4.e = str2;
                    xt5Var.g.put(str2, lt5Var4);
                    lt5Var4.q = new File(og4.B(4), rh4.q(Utilities.a(g.g), "_temp.jpg"));
                    lt5Var4.p = file;
                    kt5 kt5Var3 = new kt5(xt5Var, lt5Var4);
                    lt5Var4.s = kt5Var3;
                    xt5Var.o.add(kt5Var3);
                    xt5Var.Q(false);
                    return;
                }
                return;
        }
    }
}
