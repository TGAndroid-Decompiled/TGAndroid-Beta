package defpackage;

import android.os.SystemClock;
public final class bb9 implements Runnable {
    public final byte a;
    public final db9 b;

    public bb9(db9 db9Var, byte b) {
        this.a = b;
        this.b = db9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        db9 db9Var = this.b;
        switch (b) {
            case 0:
                db9Var.s0 = false;
                db9Var.A0 = false;
                db9Var.w0 = SystemClock.elapsedRealtime();
                db9Var.v0 = true;
                db9Var.x0 = false;
                db9Var.K.c(false);
                db9Var.L.c(false);
                db9Var.M.c(false);
                ((ngb) db9Var.a).e(true);
                return;
            case 1:
                db9Var.R = System.currentTimeMillis();
                db9Var.S = 0L;
                db9Var.s0 = true;
                ((ngb) db9Var.a).a.K0.a(0L, true);
                return;
            case 2:
                if (!db9Var.s0 && !db9Var.b()) {
                    if (!((ngb) db9Var.a).a.Z()) {
                        db9Var.x0 = false;
                        db9Var.K.c(false);
                        db9Var.L.c(false);
                        db9Var.M.c(false);
                        return;
                    }
                    db9Var.A0 = true;
                    db9Var.B0 = true;
                    ((ngb) db9Var.a).f(new bb9(db9Var, (byte) 4), true);
                    return;
                }
                return;
            case 3:
                if (!db9Var.s0 && !db9Var.b()) {
                    sgb sgbVar = ((ngb) db9Var.a).a.C0;
                    if (sgbVar != null) {
                        sgbVar.toggleDual();
                    }
                    db9Var.d(360.0f);
                    db9Var.x0 = false;
                    db9Var.K.c(false);
                    db9Var.L.c(false);
                    db9Var.M.c(false);
                    return;
                }
                return;
            default:
                db9Var.R = System.currentTimeMillis();
                db9Var.s0 = true;
                cb9 cb9Var = db9Var.a;
                db9Var.S = 0L;
                ((ngb) cb9Var).a.K0.a(0L, true);
                return;
        }
    }
}
