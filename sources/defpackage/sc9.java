package defpackage;

import android.os.SystemClock;
public final class sc9 implements Runnable {
    public final byte a;
    public final uc9 b;

    public sc9(uc9 uc9Var, byte b) {
        this.a = b;
        this.b = uc9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uc9 uc9Var = this.b;
        switch (b) {
            case 0:
                uc9Var.s0 = false;
                uc9Var.A0 = false;
                uc9Var.w0 = SystemClock.elapsedRealtime();
                uc9Var.v0 = true;
                uc9Var.x0 = false;
                uc9Var.K.c(false);
                uc9Var.L.c(false);
                uc9Var.M.c(false);
                ((kib) uc9Var.a).e(true);
                return;
            case 1:
                uc9Var.R = System.currentTimeMillis();
                uc9Var.S = 0L;
                uc9Var.s0 = true;
                ((kib) uc9Var.a).a.K0.a(0L, true);
                return;
            case 2:
                if (!uc9Var.s0 && !uc9Var.b()) {
                    if (!((kib) uc9Var.a).a.Z()) {
                        uc9Var.x0 = false;
                        uc9Var.K.c(false);
                        uc9Var.L.c(false);
                        uc9Var.M.c(false);
                        return;
                    }
                    uc9Var.A0 = true;
                    uc9Var.B0 = true;
                    ((kib) uc9Var.a).f(new sc9(uc9Var, (byte) 4), true);
                    return;
                }
                return;
            case 3:
                if (!uc9Var.s0 && !uc9Var.b()) {
                    pib pibVar = ((kib) uc9Var.a).a.C0;
                    if (pibVar != null) {
                        pibVar.toggleDual();
                    }
                    uc9Var.d(360.0f);
                    uc9Var.x0 = false;
                    uc9Var.K.c(false);
                    uc9Var.L.c(false);
                    uc9Var.M.c(false);
                    return;
                }
                return;
            default:
                uc9Var.R = System.currentTimeMillis();
                uc9Var.s0 = true;
                tc9 tc9Var = uc9Var.a;
                uc9Var.S = 0L;
                ((kib) tc9Var).a.K0.a(0L, true);
                return;
        }
    }
}
