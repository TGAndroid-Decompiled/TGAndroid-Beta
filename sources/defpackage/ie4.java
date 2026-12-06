package defpackage;

import org.telegram.messenger.a;
public final class ie4 implements Runnable {
    public final byte a;
    public final ne4 b;
    public final boolean c;

    public ie4(ne4 ne4Var, boolean z, byte b) {
        this.a = b;
        this.b = ne4Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        ne4 ne4Var = this.b;
        switch (b) {
            case 0:
                try {
                    ne4Var.i(0, z, false);
                    return;
                } catch (Exception unused) {
                    ne4Var.h(0, false);
                    return;
                }
            case 1:
                String str = ne4Var.P0;
                if (j21.a) {
                    if4.b("finished downloading file to " + ne4Var.L0 + " time = " + (System.currentTimeMillis() - ne4Var.d1) + " dc = " + ne4Var.T + " size = " + ul.j0(ne4Var.b0, false, false));
                }
                if (z) {
                    int i = ne4Var.b1;
                    if (i == 50331648) {
                        p9b.c(ne4Var.R).g(a.f(), 3, 1);
                    } else if (i == 33554432) {
                        p9b.c(ne4Var.R).g(a.f(), 2, 1);
                    } else if (i == 16777216) {
                        p9b.c(ne4Var.R).g(a.f(), 4, 1);
                    } else if (i == 67108864) {
                        if (str != null && (str.toLowerCase().endsWith("mp3") || str.toLowerCase().endsWith("m4a"))) {
                            p9b.c(ne4Var.R).g(a.f(), 7, 1);
                        } else {
                            p9b.c(ne4Var.R).g(a.f(), 5, 1);
                        }
                    }
                }
                ne4Var.g0.c(ne4Var, ne4Var.L0);
                return;
            default:
                ne4Var.Q = 0L;
                ne4Var.c(null, true, true);
                ne4Var.y = z;
                if (ne4Var.j0 != 0 && !ne4Var.e && !ne4Var.j && !ne4Var.r0) {
                    ne4Var.r();
                }
                ne4Var.q(-1);
                return;
        }
    }
}
