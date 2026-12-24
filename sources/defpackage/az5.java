package defpackage;

import java.io.File;
import org.telegram.messenger.Utilities;
public final class az5 implements Runnable {
    public final byte a;
    public final wz5 b;
    public final String c;

    public az5(wz5 wz5Var, String str, byte b) {
        this.a = b;
        this.b = wz5Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        wz5 wz5Var = this.b;
        switch (b) {
            case 0:
                kz5 kz5Var = (kz5) wz5Var.g.get(str);
                if (kz5Var != null) {
                    rz5 rz5Var = kz5Var.t;
                    if (rz5Var != null) {
                        rz5 rz5Var2 = new rz5(wz5Var, rz5Var.a, rz5Var.c);
                        kz5Var.t = rz5Var2;
                        wz5Var.n.add(rz5Var2);
                    }
                    wz5Var.R(false);
                    return;
                }
                return;
            case 1:
                kz5 kz5Var2 = (kz5) wz5Var.g.get(str);
                if (kz5Var2 != null) {
                    jz5 jz5Var = kz5Var2.s;
                    if (jz5Var != null) {
                        jz5 jz5Var2 = new jz5(wz5Var, jz5Var.a);
                        kz5Var2.s = jz5Var2;
                        wz5Var.o.add(jz5Var2);
                    }
                    wz5Var.Q(false);
                    return;
                }
                return;
            case 2:
                kz5 kz5Var3 = (kz5) wz5Var.g.get(str);
                if (kz5Var3 != null) {
                    kz5Var3.c(null, null);
                    return;
                }
                return;
            case 3:
                wz5Var.w.remove(str);
                return;
            default:
                String x = wz5.x(str, "jpg");
                String str2 = Utilities.a(str) + "." + x;
                File file = new File(ok4.B(4), str2);
                if (!file.exists()) {
                    xz5 g = xz5.g(str);
                    kz5 kz5Var4 = new kz5(wz5Var);
                    kz5Var4.m = 1;
                    kz5Var4.d = Utilities.a(str);
                    kz5Var4.f = null;
                    kz5Var4.i = g;
                    kz5Var4.g = x;
                    kz5Var4.j = null;
                    byte b2 = g.p;
                    if (b2 != 0) {
                        kz5Var4.l = b2;
                    }
                    kz5Var4.e = str2;
                    wz5Var.g.put(str2, kz5Var4);
                    kz5Var4.q = new File(ok4.B(4), rl4.q(Utilities.a(g.g), "_temp.jpg"));
                    kz5Var4.p = file;
                    jz5 jz5Var3 = new jz5(wz5Var, kz5Var4);
                    kz5Var4.s = jz5Var3;
                    wz5Var.o.add(jz5Var3);
                    wz5Var.Q(false);
                    return;
                }
                return;
        }
    }
}
