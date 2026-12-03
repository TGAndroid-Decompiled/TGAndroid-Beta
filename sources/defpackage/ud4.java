package defpackage;

import org.telegram.messenger.a;
public final class ud4 implements Runnable {
    public final byte a;
    public final zd4 b;
    public final boolean c;

    public ud4(zd4 zd4Var, boolean z, byte b) {
        this.a = b;
        this.b = zd4Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        zd4 zd4Var = this.b;
        switch (b) {
            case 0:
                try {
                    zd4Var.i(0, z, false);
                    return;
                } catch (Exception unused) {
                    zd4Var.h(0, false);
                    return;
                }
            case 1:
                String str = zd4Var.P0;
                if (d21.a) {
                    ue4.b("finished downloading file to " + zd4Var.L0 + " time = " + (System.currentTimeMillis() - zd4Var.d1) + " dc = " + zd4Var.T + " size = " + ol.j0(zd4Var.b0, false, false));
                }
                if (z) {
                    int i = zd4Var.b1;
                    if (i == 50331648) {
                        s7b.c(zd4Var.R).g(a.f(), 3, 1);
                    } else if (i == 33554432) {
                        s7b.c(zd4Var.R).g(a.f(), 2, 1);
                    } else if (i == 16777216) {
                        s7b.c(zd4Var.R).g(a.f(), 4, 1);
                    } else if (i == 67108864) {
                        if (str != null && (str.toLowerCase().endsWith("mp3") || str.toLowerCase().endsWith("m4a"))) {
                            s7b.c(zd4Var.R).g(a.f(), 7, 1);
                        } else {
                            s7b.c(zd4Var.R).g(a.f(), 5, 1);
                        }
                    }
                }
                zd4Var.g0.c(zd4Var, zd4Var.L0);
                return;
            default:
                zd4Var.Q = 0L;
                zd4Var.c(null, true, true);
                zd4Var.y = z;
                if (zd4Var.j0 != 0 && !zd4Var.e && !zd4Var.j && !zd4Var.r0) {
                    zd4Var.r();
                }
                zd4Var.q(-1);
                return;
        }
    }
}
