package defpackage;

import org.telegram.messenger.a;
public final class tj4 implements Runnable {
    public final byte a;
    public final yj4 b;
    public final boolean c;

    public tj4(yj4 yj4Var, boolean z, byte b) {
        this.a = b;
        this.b = yj4Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        yj4 yj4Var = this.b;
        switch (b) {
            case 0:
                try {
                    yj4Var.i(0, z, false);
                    return;
                } catch (Exception unused) {
                    yj4Var.h(0, false);
                    return;
                }
            case 1:
                String str = yj4Var.Q0;
                if (g41.a) {
                    tk4.b("finished downloading file to " + yj4Var.M0 + " time = " + (System.currentTimeMillis() - yj4Var.e1) + " dc = " + yj4Var.U + " size = " + cn.j0(yj4Var.c0, false, false));
                }
                if (z) {
                    int i = yj4Var.c1;
                    if (i == 50331648) {
                        plb.c(yj4Var.S).g(a.f(), 3, 1);
                    } else if (i == 33554432) {
                        plb.c(yj4Var.S).g(a.f(), 2, 1);
                    } else if (i == 16777216) {
                        plb.c(yj4Var.S).g(a.f(), 4, 1);
                    } else if (i == 67108864) {
                        if (str != null && (str.toLowerCase().endsWith("mp3") || str.toLowerCase().endsWith("m4a"))) {
                            plb.c(yj4Var.S).g(a.f(), 7, 1);
                        } else {
                            plb.c(yj4Var.S).g(a.f(), 5, 1);
                        }
                    }
                }
                yj4Var.h0.c(yj4Var, yj4Var.M0);
                return;
            default:
                yj4Var.R = 0L;
                yj4Var.c(null, true, true);
                yj4Var.z = z;
                if (yj4Var.k0 != 0 && !yj4Var.e && !yj4Var.j && !yj4Var.s0) {
                    yj4Var.r();
                }
                yj4Var.q(-1);
                return;
        }
    }
}
