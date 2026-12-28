package defpackage;

import android.os.SystemClock;
public final class be9 implements Runnable {
    public final byte a;
    public final de9 b;

    public be9(de9 de9Var, byte b) {
        this.a = b;
        this.b = de9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        de9 de9Var = this.b;
        switch (b) {
            case 0:
                de9Var.v0 = false;
                de9Var.D0 = false;
                de9Var.z0 = SystemClock.elapsedRealtime();
                de9Var.y0 = true;
                de9Var.A0 = false;
                de9Var.N.c(false);
                de9Var.O.c(false);
                de9Var.P.c(false);
                ((xib) de9Var.a).e(true);
                return;
            case 1:
                de9Var.U = System.currentTimeMillis();
                de9Var.V = 0L;
                de9Var.v0 = true;
                ((xib) de9Var.a).a.N0.a(0L, true);
                return;
            case 2:
                if (!de9Var.v0 && !de9Var.b()) {
                    if (!((xib) de9Var.a).a.Z()) {
                        de9Var.A0 = false;
                        de9Var.N.c(false);
                        de9Var.O.c(false);
                        de9Var.P.c(false);
                        return;
                    }
                    de9Var.D0 = true;
                    de9Var.E0 = true;
                    ((xib) de9Var.a).f(new be9(de9Var, (byte) 4), true);
                    return;
                }
                return;
            case 3:
                if (!de9Var.v0 && !de9Var.b()) {
                    cjb cjbVar = ((xib) de9Var.a).a.F0;
                    if (cjbVar != null) {
                        cjbVar.toggleDual();
                    }
                    de9Var.d(360.0f);
                    de9Var.A0 = false;
                    de9Var.N.c(false);
                    de9Var.O.c(false);
                    de9Var.P.c(false);
                    return;
                }
                return;
            default:
                de9Var.U = System.currentTimeMillis();
                de9Var.v0 = true;
                ce9 ce9Var = de9Var.a;
                de9Var.V = 0L;
                ((xib) ce9Var).a.N0.a(0L, true);
                return;
        }
    }
}
