package defpackage;

import android.os.SystemClock;
public final class fn9 implements Runnable {
    public final byte a;
    public final hn9 b;

    public fn9(hn9 hn9Var, byte b) {
        this.a = b;
        this.b = hn9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hn9 hn9Var = this.b;
        switch (b) {
            case 0:
                hn9Var.v0 = false;
                hn9Var.D0 = false;
                hn9Var.z0 = SystemClock.elapsedRealtime();
                hn9Var.y0 = true;
                hn9Var.A0 = false;
                hn9Var.N.c(false);
                hn9Var.O.c(false);
                hn9Var.P.c(false);
                ((lub) hn9Var.a).e(true);
                return;
            case 1:
                hn9Var.U = System.currentTimeMillis();
                hn9Var.V = 0L;
                hn9Var.v0 = true;
                ((lub) hn9Var.a).a.N0.a(0L, true);
                return;
            case 2:
                if (!hn9Var.v0 && !hn9Var.b()) {
                    if (!((lub) hn9Var.a).a.Z()) {
                        hn9Var.A0 = false;
                        hn9Var.N.c(false);
                        hn9Var.O.c(false);
                        hn9Var.P.c(false);
                        return;
                    }
                    hn9Var.D0 = true;
                    hn9Var.E0 = true;
                    ((lub) hn9Var.a).f(new fn9(hn9Var, (byte) 4), true);
                    return;
                }
                return;
            case 3:
                if (!hn9Var.v0 && !hn9Var.b()) {
                    rub rubVar = ((lub) hn9Var.a).a.F0;
                    if (rubVar != null) {
                        rubVar.toggleDual();
                    }
                    hn9Var.d(360.0f);
                    hn9Var.A0 = false;
                    hn9Var.N.c(false);
                    hn9Var.O.c(false);
                    hn9Var.P.c(false);
                    return;
                }
                return;
            default:
                hn9Var.U = System.currentTimeMillis();
                hn9Var.v0 = true;
                gn9 gn9Var = hn9Var.a;
                hn9Var.V = 0L;
                ((lub) gn9Var).a.N0.a(0L, true);
                return;
        }
    }
}
