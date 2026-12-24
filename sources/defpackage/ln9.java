package defpackage;

import android.os.SystemClock;
public final class ln9 implements Runnable {
    public final byte a;
    public final nn9 b;

    public ln9(nn9 nn9Var, byte b) {
        this.a = b;
        this.b = nn9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nn9 nn9Var = this.b;
        switch (b) {
            case 0:
                nn9Var.v0 = false;
                nn9Var.D0 = false;
                nn9Var.z0 = SystemClock.elapsedRealtime();
                nn9Var.y0 = true;
                nn9Var.A0 = false;
                nn9Var.N.c(false);
                nn9Var.O.c(false);
                nn9Var.P.c(false);
                ((sub) nn9Var.a).e(true);
                return;
            case 1:
                nn9Var.U = System.currentTimeMillis();
                nn9Var.V = 0L;
                nn9Var.v0 = true;
                ((sub) nn9Var.a).a.N0.a(0L, true);
                return;
            case 2:
                if (!nn9Var.v0 && !nn9Var.b()) {
                    if (!((sub) nn9Var.a).a.Z()) {
                        nn9Var.A0 = false;
                        nn9Var.N.c(false);
                        nn9Var.O.c(false);
                        nn9Var.P.c(false);
                        return;
                    }
                    nn9Var.D0 = true;
                    nn9Var.E0 = true;
                    ((sub) nn9Var.a).f(new ln9(nn9Var, (byte) 4), true);
                    return;
                }
                return;
            case 3:
                if (!nn9Var.v0 && !nn9Var.b()) {
                    yub yubVar = ((sub) nn9Var.a).a.F0;
                    if (yubVar != null) {
                        yubVar.toggleDual();
                    }
                    nn9Var.d(360.0f);
                    nn9Var.A0 = false;
                    nn9Var.N.c(false);
                    nn9Var.O.c(false);
                    nn9Var.P.c(false);
                    return;
                }
                return;
            default:
                nn9Var.U = System.currentTimeMillis();
                nn9Var.v0 = true;
                mn9 mn9Var = nn9Var.a;
                nn9Var.V = 0L;
                ((sub) mn9Var).a.N0.a(0L, true);
                return;
        }
    }
}
