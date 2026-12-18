package defpackage;

import org.telegram.messenger.a;
public final class pi4 implements Runnable {
    public final byte a;
    public final ui4 b;
    public final boolean c;

    public pi4(ui4 ui4Var, boolean z, byte b) {
        this.a = b;
        this.b = ui4Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        ui4 ui4Var = this.b;
        switch (b) {
            case 0:
                try {
                    ui4Var.i(0, z, false);
                    return;
                } catch (Exception unused) {
                    ui4Var.h(0, false);
                    return;
                }
            case 1:
                String str = ui4Var.P0;
                if (g31.a) {
                    pj4.b("finished downloading file to " + ui4Var.L0 + " time = " + (System.currentTimeMillis() - ui4Var.d1) + " dc = " + ui4Var.T + " size = " + cm.j0(ui4Var.b0, false, false));
                }
                if (z) {
                    int i = ui4Var.b1;
                    if (i == 50331648) {
                        rjb.c(ui4Var.R).g(a.f(), 3, 1);
                    } else if (i == 33554432) {
                        rjb.c(ui4Var.R).g(a.f(), 2, 1);
                    } else if (i == 16777216) {
                        rjb.c(ui4Var.R).g(a.f(), 4, 1);
                    } else if (i == 67108864) {
                        if (str != null && (str.toLowerCase().endsWith("mp3") || str.toLowerCase().endsWith("m4a"))) {
                            rjb.c(ui4Var.R).g(a.f(), 7, 1);
                        } else {
                            rjb.c(ui4Var.R).g(a.f(), 5, 1);
                        }
                    }
                }
                ui4Var.g0.c(ui4Var, ui4Var.L0);
                return;
            default:
                ui4Var.Q = 0L;
                ui4Var.c(null, true, true);
                ui4Var.y = z;
                if (ui4Var.j0 != 0 && !ui4Var.e && !ui4Var.j && !ui4Var.r0) {
                    ui4Var.r();
                }
                ui4Var.q(-1);
                return;
        }
    }
}
