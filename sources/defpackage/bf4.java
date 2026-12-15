package defpackage;

import org.telegram.messenger.a;
public final class bf4 implements Runnable {
    public final byte a;
    public final gf4 b;
    public final boolean c;

    public bf4(gf4 gf4Var, boolean z, byte b) {
        this.a = b;
        this.b = gf4Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        gf4 gf4Var = this.b;
        switch (b) {
            case 0:
                try {
                    gf4Var.i(0, z, false);
                    return;
                } catch (Exception unused) {
                    gf4Var.h(0, false);
                    return;
                }
            case 1:
                String str = gf4Var.P0;
                if (o21.a) {
                    bg4.b("finished downloading file to " + gf4Var.L0 + " time = " + (System.currentTimeMillis() - gf4Var.d1) + " dc = " + gf4Var.T + " size = " + bm.j0(gf4Var.b0, false, false));
                }
                if (z) {
                    int i = gf4Var.b1;
                    if (i == 50331648) {
                        wbb.c(gf4Var.R).g(a.f(), 3, 1);
                    } else if (i == 33554432) {
                        wbb.c(gf4Var.R).g(a.f(), 2, 1);
                    } else if (i == 16777216) {
                        wbb.c(gf4Var.R).g(a.f(), 4, 1);
                    } else if (i == 67108864) {
                        if (str != null && (str.toLowerCase().endsWith("mp3") || str.toLowerCase().endsWith("m4a"))) {
                            wbb.c(gf4Var.R).g(a.f(), 7, 1);
                        } else {
                            wbb.c(gf4Var.R).g(a.f(), 5, 1);
                        }
                    }
                }
                gf4Var.g0.c(gf4Var, gf4Var.L0);
                return;
            default:
                gf4Var.Q = 0L;
                gf4Var.c(null, true, true);
                gf4Var.y = z;
                if (gf4Var.j0 != 0 && !gf4Var.e && !gf4Var.j && !gf4Var.r0) {
                    gf4Var.r();
                }
                gf4Var.q(-1);
                return;
        }
    }
}
