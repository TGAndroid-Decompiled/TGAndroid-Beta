package defpackage;

import org.telegram.messenger.a;
public final class uf4 implements Runnable {
    public final byte a;
    public final zf4 b;
    public final boolean c;

    public uf4(zf4 zf4Var, boolean z, byte b) {
        this.a = b;
        this.b = zf4Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        zf4 zf4Var = this.b;
        switch (b) {
            case 0:
                try {
                    zf4Var.k(0, z, false);
                    return;
                } catch (Exception unused) {
                    zf4Var.j(0, false);
                    return;
                }
            case 1:
                String str = zf4Var.M0;
                if (y21.a) {
                    tg4.b("finished downloading file to " + zf4Var.I0 + " time = " + (System.currentTimeMillis() - zf4Var.a1) + " dc = " + zf4Var.S + " size = " + nm.j0(zf4Var.a0, false, false));
                }
                if (z) {
                    int i = zf4Var.Y0;
                    if (i == 50331648) {
                        bab.c(zf4Var.Q).g(a.f(), 3, 1);
                    } else if (i == 33554432) {
                        bab.c(zf4Var.Q).g(a.f(), 2, 1);
                    } else if (i == 16777216) {
                        bab.c(zf4Var.Q).g(a.f(), 4, 1);
                    } else if (i == 67108864) {
                        if (str != null && (str.toLowerCase().endsWith("mp3") || str.toLowerCase().endsWith("m4a"))) {
                            bab.c(zf4Var.Q).g(a.f(), 7, 1);
                        } else {
                            bab.c(zf4Var.Q).g(a.f(), 5, 1);
                        }
                    }
                }
                zf4Var.f0.c(zf4Var, zf4Var.I0);
                return;
            default:
                zf4Var.P = 0L;
                zf4Var.e(null, true, true);
                zf4Var.y = z;
                if (zf4Var.i0 != 0 && !zf4Var.e && !zf4Var.j && !zf4Var.q0) {
                    zf4Var.t();
                }
                zf4Var.s(-1);
                return;
        }
    }
}
