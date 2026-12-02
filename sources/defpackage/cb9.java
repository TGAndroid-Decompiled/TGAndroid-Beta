package defpackage;

import android.os.SystemClock;
public final class cb9 implements Runnable {
    public final byte a;
    public final eb9 b;

    public cb9(eb9 eb9Var, byte b) {
        this.a = b;
        this.b = eb9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        eb9 eb9Var = this.b;
        switch (b) {
            case 0:
                eb9Var.s0 = false;
                eb9Var.A0 = false;
                eb9Var.w0 = SystemClock.elapsedRealtime();
                eb9Var.v0 = true;
                eb9Var.x0 = false;
                eb9Var.K.c(false);
                eb9Var.L.c(false);
                eb9Var.M.c(false);
                ((ogb) eb9Var.a).e(true);
                return;
            case 1:
                eb9Var.R = System.currentTimeMillis();
                eb9Var.S = 0L;
                eb9Var.s0 = true;
                ((ogb) eb9Var.a).a.K0.a(0L, true);
                return;
            case 2:
                if (!eb9Var.s0 && !eb9Var.b()) {
                    if (!((ogb) eb9Var.a).a.Z()) {
                        eb9Var.x0 = false;
                        eb9Var.K.c(false);
                        eb9Var.L.c(false);
                        eb9Var.M.c(false);
                        return;
                    }
                    eb9Var.A0 = true;
                    eb9Var.B0 = true;
                    ((ogb) eb9Var.a).f(new cb9(eb9Var, (byte) 4), true);
                    return;
                }
                return;
            case 3:
                if (!eb9Var.s0 && !eb9Var.b()) {
                    tgb tgbVar = ((ogb) eb9Var.a).a.C0;
                    if (tgbVar != null) {
                        tgbVar.toggleDual();
                    }
                    eb9Var.d(360.0f);
                    eb9Var.x0 = false;
                    eb9Var.K.c(false);
                    eb9Var.L.c(false);
                    eb9Var.M.c(false);
                    return;
                }
                return;
            default:
                eb9Var.R = System.currentTimeMillis();
                eb9Var.s0 = true;
                db9 db9Var = eb9Var.a;
                eb9Var.S = 0L;
                ((ogb) db9Var).a.K0.a(0L, true);
                return;
        }
    }
}
