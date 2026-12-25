package defpackage;

import org.telegram.messenger.a;
public final class rj4 implements Runnable {
    public final byte a;
    public final wj4 b;
    public final boolean c;

    public rj4(wj4 wj4Var, boolean z, byte b) {
        this.a = b;
        this.b = wj4Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        wj4 wj4Var = this.b;
        switch (b) {
            case 0:
                try {
                    wj4Var.i(0, z, false);
                    return;
                } catch (Exception unused) {
                    wj4Var.h(0, false);
                    return;
                }
            case 1:
                String str = wj4Var.Q0;
                if (e41.a) {
                    rk4.b("finished downloading file to " + wj4Var.M0 + " time = " + (System.currentTimeMillis() - wj4Var.e1) + " dc = " + wj4Var.U + " size = " + cn.j0(wj4Var.c0, false, false));
                }
                if (z) {
                    int i = wj4Var.c1;
                    if (i == 50331648) {
                        qkb.c(wj4Var.S).g(a.f(), 3, 1);
                    } else if (i == 33554432) {
                        qkb.c(wj4Var.S).g(a.f(), 2, 1);
                    } else if (i == 16777216) {
                        qkb.c(wj4Var.S).g(a.f(), 4, 1);
                    } else if (i == 67108864) {
                        if (str != null && (str.toLowerCase().endsWith("mp3") || str.toLowerCase().endsWith("m4a"))) {
                            qkb.c(wj4Var.S).g(a.f(), 7, 1);
                        } else {
                            qkb.c(wj4Var.S).g(a.f(), 5, 1);
                        }
                    }
                }
                wj4Var.h0.c(wj4Var, wj4Var.M0);
                return;
            default:
                wj4Var.R = 0L;
                wj4Var.c(null, true, true);
                wj4Var.z = z;
                if (wj4Var.k0 != 0 && !wj4Var.e && !wj4Var.j && !wj4Var.s0) {
                    wj4Var.r();
                }
                wj4Var.q(-1);
                return;
        }
    }
}
