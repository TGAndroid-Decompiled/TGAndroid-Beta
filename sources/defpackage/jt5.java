package defpackage;

import java.io.File;
import org.telegram.messenger.Utilities;
public final class jt5 implements Runnable {
    public final byte a;
    public final fu5 b;
    public final String c;

    public jt5(fu5 fu5Var, String str, byte b) {
        this.a = b;
        this.b = fu5Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        fu5 fu5Var = this.b;
        switch (b) {
            case 0:
                tt5 tt5Var = (tt5) fu5Var.g.get(str);
                if (tt5Var != null) {
                    au5 au5Var = tt5Var.t;
                    if (au5Var != null) {
                        au5 au5Var2 = new au5(fu5Var, au5Var.a, au5Var.c);
                        tt5Var.t = au5Var2;
                        fu5Var.n.add(au5Var2);
                    }
                    fu5Var.R(false);
                    return;
                }
                return;
            case 1:
                tt5 tt5Var2 = (tt5) fu5Var.g.get(str);
                if (tt5Var2 != null) {
                    st5 st5Var = tt5Var2.s;
                    if (st5Var != null) {
                        st5 st5Var2 = new st5(fu5Var, st5Var.a);
                        tt5Var2.s = st5Var2;
                        fu5Var.o.add(st5Var2);
                    }
                    fu5Var.Q(false);
                    return;
                }
                return;
            case 2:
                tt5 tt5Var3 = (tt5) fu5Var.g.get(str);
                if (tt5Var3 != null) {
                    tt5Var3.c(null, null);
                    return;
                }
                return;
            case 3:
                fu5Var.w.remove(str);
                return;
            default:
                String x = fu5.x(str, "jpg");
                String str2 = Utilities.a(str) + "." + x;
                File file = new File(uf4.B(4), str2);
                if (!file.exists()) {
                    gu5 g = gu5.g(str);
                    tt5 tt5Var4 = new tt5(fu5Var);
                    tt5Var4.m = 1;
                    tt5Var4.d = Utilities.a(str);
                    tt5Var4.f = null;
                    tt5Var4.i = g;
                    tt5Var4.g = x;
                    tt5Var4.j = null;
                    byte b2 = g.p;
                    if (b2 != 0) {
                        tt5Var4.l = b2;
                    }
                    tt5Var4.e = str2;
                    fu5Var.g.put(str2, tt5Var4);
                    tt5Var4.q = new File(uf4.B(4), ho4.o(Utilities.a(g.g), "_temp.jpg"));
                    tt5Var4.p = file;
                    st5 st5Var3 = new st5(fu5Var, tt5Var4);
                    tt5Var4.s = st5Var3;
                    fu5Var.o.add(st5Var3);
                    fu5Var.Q(false);
                    return;
                }
                return;
        }
    }
}
