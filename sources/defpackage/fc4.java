package defpackage;

import org.telegram.messenger.a;
public final class fc4 implements Runnable {
    public final byte a;
    public final kc4 b;
    public final boolean c;

    public fc4(kc4 kc4Var, boolean z, byte b) {
        this.a = b;
        this.b = kc4Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        kc4 kc4Var = this.b;
        switch (b) {
            case 0:
                try {
                    kc4Var.i(0, z, false);
                    return;
                } catch (Exception unused) {
                    kc4Var.h(0, false);
                    return;
                }
            case 1:
                String str = kc4Var.P0;
                if (f21.a) {
                    fd4.b("finished downloading file to " + kc4Var.L0 + " time = " + (System.currentTimeMillis() - kc4Var.d1) + " dc = " + kc4Var.T + " size = " + hm.i0(kc4Var.b0, false, false));
                }
                if (z) {
                    int i = kc4Var.b1;
                    if (i == 50331648) {
                        u4b.c(kc4Var.R).g(a.f(), 3, 1);
                    } else if (i == 33554432) {
                        u4b.c(kc4Var.R).g(a.f(), 2, 1);
                    } else if (i == 16777216) {
                        u4b.c(kc4Var.R).g(a.f(), 4, 1);
                    } else if (i == 67108864) {
                        if (str != null && (str.toLowerCase().endsWith("mp3") || str.toLowerCase().endsWith("m4a"))) {
                            u4b.c(kc4Var.R).g(a.f(), 7, 1);
                        } else {
                            u4b.c(kc4Var.R).g(a.f(), 5, 1);
                        }
                    }
                }
                kc4Var.g0.c(kc4Var, kc4Var.L0);
                return;
            default:
                kc4Var.Q = 0L;
                kc4Var.c(null, true, true);
                kc4Var.y = z;
                if (kc4Var.j0 != 0 && !kc4Var.e && !kc4Var.j && !kc4Var.r0) {
                    kc4Var.r();
                }
                kc4Var.q(-1);
                return;
        }
    }
}
