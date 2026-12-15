package defpackage;

import android.os.SystemClock;
public final class ue9 implements Runnable {
    public final byte a;
    public final we9 b;

    public ue9(we9 we9Var, byte b) {
        this.a = b;
        this.b = we9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        we9 we9Var = this.b;
        switch (b) {
            case 0:
                we9Var.s0 = false;
                we9Var.A0 = false;
                we9Var.w0 = SystemClock.elapsedRealtime();
                we9Var.v0 = true;
                we9Var.x0 = false;
                we9Var.K.c(false);
                we9Var.L.c(false);
                we9Var.M.c(false);
                ((xkb) we9Var.a).e(true);
                return;
            case 1:
                we9Var.R = System.currentTimeMillis();
                we9Var.S = 0L;
                we9Var.s0 = true;
                ((xkb) we9Var.a).a.K0.a(0L, true);
                return;
            case 2:
                if (!we9Var.s0 && !we9Var.b()) {
                    if (!((xkb) we9Var.a).a.Z()) {
                        we9Var.x0 = false;
                        we9Var.K.c(false);
                        we9Var.L.c(false);
                        we9Var.M.c(false);
                        return;
                    }
                    we9Var.A0 = true;
                    we9Var.B0 = true;
                    ((xkb) we9Var.a).f(new ue9(we9Var, (byte) 4), true);
                    return;
                }
                return;
            case 3:
                if (!we9Var.s0 && !we9Var.b()) {
                    clb clbVar = ((xkb) we9Var.a).a.C0;
                    if (clbVar != null) {
                        clbVar.toggleDual();
                    }
                    we9Var.d(360.0f);
                    we9Var.x0 = false;
                    we9Var.K.c(false);
                    we9Var.L.c(false);
                    we9Var.M.c(false);
                    return;
                }
                return;
            default:
                we9Var.R = System.currentTimeMillis();
                we9Var.s0 = true;
                ve9 ve9Var = we9Var.a;
                we9Var.S = 0L;
                ((xkb) ve9Var).a.K0.a(0L, true);
                return;
        }
    }
}
