package defpackage;

import org.telegram.messenger.a;
public final class me4 implements Runnable {
    public final byte a;
    public final re4 b;
    public final boolean c;

    public me4(re4 re4Var, boolean z, byte b) {
        this.a = b;
        this.b = re4Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        re4 re4Var = this.b;
        switch (b) {
            case 0:
                try {
                    re4Var.i(0, z, false);
                    return;
                } catch (Exception unused) {
                    re4Var.h(0, false);
                    return;
                }
            case 1:
                String str = re4Var.P0;
                if (o21.a) {
                    mf4.b("finished downloading file to " + re4Var.L0 + " time = " + (System.currentTimeMillis() - re4Var.d1) + " dc = " + re4Var.T + " size = " + bm.j0(re4Var.b0, false, false));
                }
                if (z) {
                    int i = re4Var.b1;
                    if (i == 50331648) {
                        lab.c(re4Var.R).g(a.f(), 3, 1);
                    } else if (i == 33554432) {
                        lab.c(re4Var.R).g(a.f(), 2, 1);
                    } else if (i == 16777216) {
                        lab.c(re4Var.R).g(a.f(), 4, 1);
                    } else if (i == 67108864) {
                        if (str != null && (str.toLowerCase().endsWith("mp3") || str.toLowerCase().endsWith("m4a"))) {
                            lab.c(re4Var.R).g(a.f(), 7, 1);
                        } else {
                            lab.c(re4Var.R).g(a.f(), 5, 1);
                        }
                    }
                }
                re4Var.g0.c(re4Var, re4Var.L0);
                return;
            default:
                re4Var.Q = 0L;
                re4Var.c(null, true, true);
                re4Var.y = z;
                if (re4Var.j0 != 0 && !re4Var.e && !re4Var.j && !re4Var.r0) {
                    re4Var.r();
                }
                re4Var.q(-1);
                return;
        }
    }
}
