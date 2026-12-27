package defpackage;

import java.io.File;
import org.telegram.messenger.Utilities;
public final class ry5 implements Runnable {
    public final byte a;
    public final nz5 b;
    public final String c;

    public ry5(nz5 nz5Var, String str, byte b) {
        this.a = b;
        this.b = nz5Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        nz5 nz5Var = this.b;
        switch (b) {
            case 0:
                bz5 bz5Var = (bz5) nz5Var.g.get(str);
                if (bz5Var != null) {
                    iz5 iz5Var = bz5Var.t;
                    if (iz5Var != null) {
                        iz5 iz5Var2 = new iz5(nz5Var, iz5Var.a, iz5Var.c);
                        bz5Var.t = iz5Var2;
                        nz5Var.n.add(iz5Var2);
                    }
                    nz5Var.R(false);
                    return;
                }
                return;
            case 1:
                bz5 bz5Var2 = (bz5) nz5Var.g.get(str);
                if (bz5Var2 != null) {
                    az5 az5Var = bz5Var2.s;
                    if (az5Var != null) {
                        az5 az5Var2 = new az5(nz5Var, az5Var.a);
                        bz5Var2.s = az5Var2;
                        nz5Var.o.add(az5Var2);
                    }
                    nz5Var.Q(false);
                    return;
                }
                return;
            case 2:
                bz5 bz5Var3 = (bz5) nz5Var.g.get(str);
                if (bz5Var3 != null) {
                    bz5Var3.c(null, null);
                    return;
                }
                return;
            case 3:
                nz5Var.w.remove(str);
                return;
            default:
                String x = nz5.x(str, "jpg");
                String str2 = Utilities.a(str) + "." + x;
                File file = new File(hk4.B(4), str2);
                if (!file.exists()) {
                    oz5 g = oz5.g(str);
                    bz5 bz5Var4 = new bz5(nz5Var);
                    bz5Var4.m = 1;
                    bz5Var4.d = Utilities.a(str);
                    bz5Var4.f = null;
                    bz5Var4.i = g;
                    bz5Var4.g = x;
                    bz5Var4.j = null;
                    byte b2 = g.p;
                    if (b2 != 0) {
                        bz5Var4.l = b2;
                    }
                    bz5Var4.e = str2;
                    nz5Var.g.put(str2, bz5Var4);
                    bz5Var4.q = new File(hk4.B(4), kl4.q(Utilities.a(g.g), "_temp.jpg"));
                    bz5Var4.p = file;
                    az5 az5Var3 = new az5(nz5Var, bz5Var4);
                    bz5Var4.s = az5Var3;
                    nz5Var.o.add(az5Var3);
                    nz5Var.Q(false);
                    return;
                }
                return;
        }
    }
}
