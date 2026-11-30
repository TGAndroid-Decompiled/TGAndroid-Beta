package defpackage;

import android.os.SystemClock;
public final class g99 implements Runnable {
    public final byte a;
    public final i99 b;

    public g99(i99 i99Var, byte b) {
        this.a = b;
        this.b = i99Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        i99 i99Var = this.b;
        switch (b) {
            case 0:
                i99Var.s0 = false;
                i99Var.A0 = false;
                i99Var.w0 = SystemClock.elapsedRealtime();
                i99Var.v0 = true;
                i99Var.x0 = false;
                i99Var.K.c(false);
                i99Var.L.c(false);
                i99Var.M.c(false);
                ((qeb) i99Var.a).e(true);
                return;
            case 1:
                i99Var.R = System.currentTimeMillis();
                i99Var.S = 0L;
                i99Var.s0 = true;
                ((qeb) i99Var.a).a.K0.a(0L, true);
                return;
            case 2:
                if (!i99Var.s0 && !i99Var.b()) {
                    if (!((qeb) i99Var.a).a.Z()) {
                        i99Var.x0 = false;
                        i99Var.K.c(false);
                        i99Var.L.c(false);
                        i99Var.M.c(false);
                        return;
                    }
                    i99Var.A0 = true;
                    i99Var.B0 = true;
                    ((qeb) i99Var.a).f(new g99(i99Var, (byte) 4), true);
                    return;
                }
                return;
            case 3:
                if (!i99Var.s0 && !i99Var.b()) {
                    veb vebVar = ((qeb) i99Var.a).a.C0;
                    if (vebVar != null) {
                        vebVar.toggleDual();
                    }
                    i99Var.d(360.0f);
                    i99Var.x0 = false;
                    i99Var.K.c(false);
                    i99Var.L.c(false);
                    i99Var.M.c(false);
                    return;
                }
                return;
            default:
                i99Var.R = System.currentTimeMillis();
                i99Var.s0 = true;
                h99 h99Var = i99Var.a;
                i99Var.S = 0L;
                ((qeb) h99Var).a.K0.a(0L, true);
                return;
        }
    }
}
