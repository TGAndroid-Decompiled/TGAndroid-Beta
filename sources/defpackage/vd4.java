package defpackage;

import org.telegram.messenger.a;
public final class vd4 implements Runnable {
    public final byte a;
    public final ae4 b;
    public final boolean c;

    public vd4(ae4 ae4Var, boolean z, byte b) {
        this.a = b;
        this.b = ae4Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        ae4 ae4Var = this.b;
        switch (b) {
            case 0:
                try {
                    ae4Var.i(0, z, false);
                    return;
                } catch (Exception unused) {
                    ae4Var.h(0, false);
                    return;
                }
            case 1:
                String str = ae4Var.P0;
                if (d21.a) {
                    ve4.b("finished downloading file to " + ae4Var.L0 + " time = " + (System.currentTimeMillis() - ae4Var.d1) + " dc = " + ae4Var.T + " size = " + ol.j0(ae4Var.b0, false, false));
                }
                if (z) {
                    int i = ae4Var.b1;
                    if (i == 50331648) {
                        t7b.c(ae4Var.R).g(a.f(), 3, 1);
                    } else if (i == 33554432) {
                        t7b.c(ae4Var.R).g(a.f(), 2, 1);
                    } else if (i == 16777216) {
                        t7b.c(ae4Var.R).g(a.f(), 4, 1);
                    } else if (i == 67108864) {
                        if (str != null && (str.toLowerCase().endsWith("mp3") || str.toLowerCase().endsWith("m4a"))) {
                            t7b.c(ae4Var.R).g(a.f(), 7, 1);
                        } else {
                            t7b.c(ae4Var.R).g(a.f(), 5, 1);
                        }
                    }
                }
                ae4Var.g0.c(ae4Var, ae4Var.L0);
                return;
            default:
                ae4Var.Q = 0L;
                ae4Var.c(null, true, true);
                ae4Var.y = z;
                if (ae4Var.j0 != 0 && !ae4Var.e && !ae4Var.j && !ae4Var.r0) {
                    ae4Var.r();
                }
                ae4Var.q(-1);
                return;
        }
    }
}
