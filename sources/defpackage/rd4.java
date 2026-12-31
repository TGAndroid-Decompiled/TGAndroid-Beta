package defpackage;

import org.telegram.messenger.a;
public final class rd4 implements Runnable {
    public final byte a;
    public final wd4 b;
    public final boolean c;

    public rd4(wd4 wd4Var, boolean z, byte b) {
        this.a = b;
        this.b = wd4Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        wd4 wd4Var = this.b;
        switch (b) {
            case 0:
                try {
                    wd4Var.k(0, z, false);
                    return;
                } catch (Exception unused) {
                    wd4Var.j(0, false);
                    return;
                }
            case 1:
                String str = wd4Var.M0;
                if (n21.a) {
                    qe4.b("finished downloading file to " + wd4Var.I0 + " time = " + (System.currentTimeMillis() - wd4Var.a1) + " dc = " + wd4Var.S + " size = " + pm.j0(wd4Var.a0, false, false));
                }
                if (z) {
                    int i = wd4Var.Y0;
                    if (i == 50331648) {
                        v4b.c(wd4Var.Q).g(a.f(), 3, 1);
                    } else if (i == 33554432) {
                        v4b.c(wd4Var.Q).g(a.f(), 2, 1);
                    } else if (i == 16777216) {
                        v4b.c(wd4Var.Q).g(a.f(), 4, 1);
                    } else if (i == 67108864) {
                        if (str != null && (str.toLowerCase().endsWith("mp3") || str.toLowerCase().endsWith("m4a"))) {
                            v4b.c(wd4Var.Q).g(a.f(), 7, 1);
                        } else {
                            v4b.c(wd4Var.Q).g(a.f(), 5, 1);
                        }
                    }
                }
                wd4Var.f0.c(wd4Var, wd4Var.I0);
                return;
            default:
                wd4Var.P = 0L;
                wd4Var.e(null, true, true);
                wd4Var.y = z;
                if (wd4Var.i0 != 0 && !wd4Var.e && !wd4Var.j && !wd4Var.q0) {
                    wd4Var.t();
                }
                wd4Var.s(-1);
                return;
        }
    }
}
