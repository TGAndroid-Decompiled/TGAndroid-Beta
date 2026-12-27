package defpackage;

import org.telegram.messenger.a;
public final class mj4 implements Runnable {
    public final byte a;
    public final rj4 b;
    public final boolean c;

    public mj4(rj4 rj4Var, boolean z, byte b) {
        this.a = b;
        this.b = rj4Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        rj4 rj4Var = this.b;
        switch (b) {
            case 0:
                try {
                    rj4Var.i(0, z, false);
                    return;
                } catch (Exception unused) {
                    rj4Var.h(0, false);
                    return;
                }
            case 1:
                String str = rj4Var.Q0;
                if (a41.a) {
                    mk4.b("finished downloading file to " + rj4Var.M0 + " time = " + (System.currentTimeMillis() - rj4Var.e1) + " dc = " + rj4Var.U + " size = " + an.j0(rj4Var.c0, false, false));
                }
                if (z) {
                    int i = rj4Var.c1;
                    if (i == 50331648) {
                        ilb.c(rj4Var.S).g(a.f(), 3, 1);
                    } else if (i == 33554432) {
                        ilb.c(rj4Var.S).g(a.f(), 2, 1);
                    } else if (i == 16777216) {
                        ilb.c(rj4Var.S).g(a.f(), 4, 1);
                    } else if (i == 67108864) {
                        if (str != null && (str.toLowerCase().endsWith("mp3") || str.toLowerCase().endsWith("m4a"))) {
                            ilb.c(rj4Var.S).g(a.f(), 7, 1);
                        } else {
                            ilb.c(rj4Var.S).g(a.f(), 5, 1);
                        }
                    }
                }
                rj4Var.h0.c(rj4Var, rj4Var.M0);
                return;
            default:
                rj4Var.R = 0L;
                rj4Var.c(null, true, true);
                rj4Var.z = z;
                if (rj4Var.k0 != 0 && !rj4Var.e && !rj4Var.j && !rj4Var.s0) {
                    rj4Var.r();
                }
                rj4Var.q(-1);
                return;
        }
    }
}
