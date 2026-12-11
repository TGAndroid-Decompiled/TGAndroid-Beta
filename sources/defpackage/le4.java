package defpackage;

import org.telegram.messenger.a;
public final class le4 implements Runnable {
    public final byte a;
    public final qe4 b;
    public final boolean c;

    public le4(qe4 qe4Var, boolean z, byte b) {
        this.a = b;
        this.b = qe4Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        qe4 qe4Var = this.b;
        switch (b) {
            case 0:
                try {
                    qe4Var.i(0, z, false);
                    return;
                } catch (Exception unused) {
                    qe4Var.h(0, false);
                    return;
                }
            case 1:
                String str = qe4Var.P0;
                if (o21.a) {
                    lf4.b("finished downloading file to " + qe4Var.L0 + " time = " + (System.currentTimeMillis() - qe4Var.d1) + " dc = " + qe4Var.T + " size = " + am.j0(qe4Var.b0, false, false));
                }
                if (z) {
                    int i = qe4Var.b1;
                    if (i == 50331648) {
                        gab.c(qe4Var.R).g(a.f(), 3, 1);
                    } else if (i == 33554432) {
                        gab.c(qe4Var.R).g(a.f(), 2, 1);
                    } else if (i == 16777216) {
                        gab.c(qe4Var.R).g(a.f(), 4, 1);
                    } else if (i == 67108864) {
                        if (str != null && (str.toLowerCase().endsWith("mp3") || str.toLowerCase().endsWith("m4a"))) {
                            gab.c(qe4Var.R).g(a.f(), 7, 1);
                        } else {
                            gab.c(qe4Var.R).g(a.f(), 5, 1);
                        }
                    }
                }
                qe4Var.g0.c(qe4Var, qe4Var.L0);
                return;
            default:
                qe4Var.Q = 0L;
                qe4Var.c(null, true, true);
                qe4Var.y = z;
                if (qe4Var.j0 != 0 && !qe4Var.e && !qe4Var.j && !qe4Var.r0) {
                    qe4Var.r();
                }
                qe4Var.q(-1);
                return;
        }
    }
}
