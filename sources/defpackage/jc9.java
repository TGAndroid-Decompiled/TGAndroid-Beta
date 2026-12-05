package defpackage;

import android.os.SystemClock;
public final class jc9 implements Runnable {
    public final byte a;
    public final lc9 b;

    public jc9(lc9 lc9Var, byte b) {
        this.a = b;
        this.b = lc9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lc9 lc9Var = this.b;
        switch (b) {
            case 0:
                lc9Var.s0 = false;
                lc9Var.A0 = false;
                lc9Var.w0 = SystemClock.elapsedRealtime();
                lc9Var.v0 = true;
                lc9Var.x0 = false;
                lc9Var.K.c(false);
                lc9Var.L.c(false);
                lc9Var.M.c(false);
                ((bib) lc9Var.a).e(true);
                return;
            case 1:
                lc9Var.R = System.currentTimeMillis();
                lc9Var.S = 0L;
                lc9Var.s0 = true;
                ((bib) lc9Var.a).a.K0.a(0L, true);
                return;
            case 2:
                if (!lc9Var.s0 && !lc9Var.b()) {
                    if (!((bib) lc9Var.a).a.Z()) {
                        lc9Var.x0 = false;
                        lc9Var.K.c(false);
                        lc9Var.L.c(false);
                        lc9Var.M.c(false);
                        return;
                    }
                    lc9Var.A0 = true;
                    lc9Var.B0 = true;
                    ((bib) lc9Var.a).f(new jc9(lc9Var, (byte) 4), true);
                    return;
                }
                return;
            case 3:
                if (!lc9Var.s0 && !lc9Var.b()) {
                    gib gibVar = ((bib) lc9Var.a).a.C0;
                    if (gibVar != null) {
                        gibVar.toggleDual();
                    }
                    lc9Var.d(360.0f);
                    lc9Var.x0 = false;
                    lc9Var.K.c(false);
                    lc9Var.L.c(false);
                    lc9Var.M.c(false);
                    return;
                }
                return;
            default:
                lc9Var.R = System.currentTimeMillis();
                lc9Var.s0 = true;
                kc9 kc9Var = lc9Var.a;
                lc9Var.S = 0L;
                ((bib) kc9Var).a.K0.a(0L, true);
                return;
        }
    }
}
