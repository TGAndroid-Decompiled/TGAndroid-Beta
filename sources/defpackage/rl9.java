package defpackage;

import android.os.SystemClock;
public final class rl9 implements Runnable {
    public final byte a;
    public final tl9 b;

    public rl9(tl9 tl9Var, byte b) {
        this.a = b;
        this.b = tl9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tl9 tl9Var = this.b;
        switch (b) {
            case 0:
                tl9Var.v0 = false;
                tl9Var.D0 = false;
                tl9Var.z0 = SystemClock.elapsedRealtime();
                tl9Var.y0 = true;
                tl9Var.A0 = false;
                tl9Var.N.c(false);
                tl9Var.O.c(false);
                tl9Var.P.c(false);
                ((rsb) tl9Var.a).e(true);
                return;
            case 1:
                tl9Var.U = System.currentTimeMillis();
                tl9Var.V = 0L;
                tl9Var.v0 = true;
                ((rsb) tl9Var.a).a.N0.a(0L, true);
                return;
            case 2:
                if (!tl9Var.v0 && !tl9Var.b()) {
                    if (!((rsb) tl9Var.a).a.Z()) {
                        tl9Var.A0 = false;
                        tl9Var.N.c(false);
                        tl9Var.O.c(false);
                        tl9Var.P.c(false);
                        return;
                    }
                    tl9Var.D0 = true;
                    tl9Var.E0 = true;
                    ((rsb) tl9Var.a).f(new rl9(tl9Var, (byte) 4), true);
                    return;
                }
                return;
            case 3:
                if (!tl9Var.v0 && !tl9Var.b()) {
                    wsb wsbVar = ((rsb) tl9Var.a).a.F0;
                    if (wsbVar != null) {
                        wsbVar.toggleDual();
                    }
                    tl9Var.d(360.0f);
                    tl9Var.A0 = false;
                    tl9Var.N.c(false);
                    tl9Var.O.c(false);
                    tl9Var.P.c(false);
                    return;
                }
                return;
            default:
                tl9Var.U = System.currentTimeMillis();
                tl9Var.v0 = true;
                sl9 sl9Var = tl9Var.a;
                tl9Var.V = 0L;
                ((rsb) sl9Var).a.N0.a(0L, true);
                return;
        }
    }
}
