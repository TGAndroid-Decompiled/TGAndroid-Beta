package defpackage;

import android.os.SystemClock;
public final class ga9 implements Runnable {
    public final byte a;
    public final ia9 b;

    public ga9(ia9 ia9Var, byte b) {
        this.a = b;
        this.b = ia9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ia9 ia9Var = this.b;
        switch (b) {
            case 0:
                ia9Var.s0 = false;
                ia9Var.A0 = false;
                ia9Var.w0 = SystemClock.elapsedRealtime();
                ia9Var.v0 = true;
                ia9Var.x0 = false;
                ia9Var.K.c(false);
                ia9Var.L.c(false);
                ia9Var.M.c(false);
                ((rfb) ia9Var.a).e(true);
                return;
            case 1:
                ia9Var.R = System.currentTimeMillis();
                ia9Var.S = 0L;
                ia9Var.s0 = true;
                ((rfb) ia9Var.a).a.K0.a(0L, true);
                return;
            case 2:
                if (!ia9Var.s0 && !ia9Var.b()) {
                    if (!((rfb) ia9Var.a).a.Z()) {
                        ia9Var.x0 = false;
                        ia9Var.K.c(false);
                        ia9Var.L.c(false);
                        ia9Var.M.c(false);
                        return;
                    }
                    ia9Var.A0 = true;
                    ia9Var.B0 = true;
                    ((rfb) ia9Var.a).f(new ga9(ia9Var, (byte) 4), true);
                    return;
                }
                return;
            case 3:
                if (!ia9Var.s0 && !ia9Var.b()) {
                    wfb wfbVar = ((rfb) ia9Var.a).a.C0;
                    if (wfbVar != null) {
                        wfbVar.toggleDual();
                    }
                    ia9Var.d(360.0f);
                    ia9Var.x0 = false;
                    ia9Var.K.c(false);
                    ia9Var.L.c(false);
                    ia9Var.M.c(false);
                    return;
                }
                return;
            default:
                ia9Var.R = System.currentTimeMillis();
                ia9Var.s0 = true;
                ha9 ha9Var = ia9Var.a;
                ia9Var.S = 0L;
                ((rfb) ha9Var).a.K0.a(0L, true);
                return;
        }
    }
}
