package defpackage;

import android.app.Activity;
public final class og9 implements Runnable {
    public final byte a;
    public final cw1 b;
    public final Activity c;
    public final stb d;
    public final u87 e;

    public og9(cw1 cw1Var, Activity activity, stb stbVar, u87 u87Var, byte b) {
        this.a = b;
        this.b = cw1Var;
        this.c = activity;
        this.d = stbVar;
        this.e = u87Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        u87 u87Var = this.e;
        stb stbVar = this.d;
        Activity activity = this.c;
        cw1 cw1Var = this.b;
        switch (b) {
            case 0:
                c41.b0(cw1Var).c(pl.P2(qf6.M0(2131754480, null), -1, 2, new m9(activity, (byte) 3), stbVar)).j();
                cw1Var.ab(u87Var);
                cw1Var.cb(u87Var);
                return;
            case 1:
                c41.b0(cw1Var).c(pl.P2(qf6.M0(2131754480, null), -1, 2, new m9(activity, (byte) 2), stbVar)).j();
                cw1Var.ab(u87Var);
                cw1Var.cb(u87Var);
                return;
            default:
                c41.b0(cw1Var).c(pl.P2(qf6.M0(2131754480, null), -1, 2, new m9(activity, (byte) 4), stbVar)).j();
                cw1Var.ab(u87Var);
                cw1Var.cb(u87Var);
                return;
        }
    }
}
