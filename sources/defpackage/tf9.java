package defpackage;

import android.os.SystemClock;
public final class tf9 implements Runnable {
    public final byte a;
    public final vf9 b;

    public tf9(vf9 vf9Var, byte b) {
        this.a = b;
        this.b = vf9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vf9 vf9Var = this.b;
        switch (b) {
            case 0:
                vf9Var.v0 = false;
                vf9Var.D0 = false;
                vf9Var.z0 = SystemClock.elapsedRealtime();
                vf9Var.y0 = true;
                vf9Var.A0 = false;
                vf9Var.N.c(false);
                vf9Var.O.c(false);
                vf9Var.P.c(false);
                ((skb) vf9Var.a).e(true);
                return;
            case 1:
                vf9Var.U = System.currentTimeMillis();
                vf9Var.V = 0L;
                vf9Var.v0 = true;
                ((skb) vf9Var.a).a.N0.a(0L, true);
                return;
            case 2:
                if (!vf9Var.v0 && !vf9Var.b()) {
                    if (!((skb) vf9Var.a).a.Z()) {
                        vf9Var.A0 = false;
                        vf9Var.N.c(false);
                        vf9Var.O.c(false);
                        vf9Var.P.c(false);
                        return;
                    }
                    vf9Var.D0 = true;
                    vf9Var.E0 = true;
                    ((skb) vf9Var.a).f(new tf9(vf9Var, (byte) 4), true);
                    return;
                }
                return;
            case 3:
                if (!vf9Var.v0 && !vf9Var.b()) {
                    xkb xkbVar = ((skb) vf9Var.a).a.F0;
                    if (xkbVar != null) {
                        xkbVar.toggleDual();
                    }
                    vf9Var.d(360.0f);
                    vf9Var.A0 = false;
                    vf9Var.N.c(false);
                    vf9Var.O.c(false);
                    vf9Var.P.c(false);
                    return;
                }
                return;
            default:
                vf9Var.U = System.currentTimeMillis();
                vf9Var.v0 = true;
                uf9 uf9Var = vf9Var.a;
                vf9Var.V = 0L;
                ((skb) uf9Var).a.N0.a(0L, true);
                return;
        }
    }
}
