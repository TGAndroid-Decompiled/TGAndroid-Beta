package defpackage;

import android.os.SystemClock;
public final class ja9 implements Runnable {
    public final byte a;
    public final la9 b;

    public ja9(la9 la9Var, byte b) {
        this.a = b;
        this.b = la9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        la9 la9Var = this.b;
        switch (b) {
            case 0:
                la9Var.s0 = false;
                la9Var.A0 = false;
                la9Var.w0 = SystemClock.elapsedRealtime();
                la9Var.v0 = true;
                la9Var.x0 = false;
                la9Var.K.c(false);
                la9Var.L.c(false);
                la9Var.M.c(false);
                ((ufb) la9Var.a).e(true);
                return;
            case 1:
                la9Var.R = System.currentTimeMillis();
                la9Var.S = 0L;
                la9Var.s0 = true;
                ((ufb) la9Var.a).a.K0.a(0L, true);
                return;
            case 2:
                if (!la9Var.s0 && !la9Var.b()) {
                    if (!((ufb) la9Var.a).a.Z()) {
                        la9Var.x0 = false;
                        la9Var.K.c(false);
                        la9Var.L.c(false);
                        la9Var.M.c(false);
                        return;
                    }
                    la9Var.A0 = true;
                    la9Var.B0 = true;
                    ((ufb) la9Var.a).f(new ja9(la9Var, (byte) 4), true);
                    return;
                }
                return;
            case 3:
                if (!la9Var.s0 && !la9Var.b()) {
                    zfb zfbVar = ((ufb) la9Var.a).a.C0;
                    if (zfbVar != null) {
                        zfbVar.toggleDual();
                    }
                    la9Var.d(360.0f);
                    la9Var.x0 = false;
                    la9Var.K.c(false);
                    la9Var.L.c(false);
                    la9Var.M.c(false);
                    return;
                }
                return;
            default:
                la9Var.R = System.currentTimeMillis();
                la9Var.s0 = true;
                ka9 ka9Var = la9Var.a;
                la9Var.S = 0L;
                ((ufb) ka9Var).a.K0.a(0L, true);
                return;
        }
    }
}
