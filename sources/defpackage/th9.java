package defpackage;

import android.app.Activity;
public final class th9 implements Runnable {
    public final byte a;
    public final bw1 b;
    public final Activity c;
    public final hvb d;
    public final e97 e;

    public th9(bw1 bw1Var, Activity activity, hvb hvbVar, e97 e97Var, byte b) {
        this.a = b;
        this.b = bw1Var;
        this.c = activity;
        this.d = hvbVar;
        this.e = e97Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e97 e97Var = this.e;
        hvb hvbVar = this.d;
        Activity activity = this.c;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                c41.b0(bw1Var).c(pl.P2(ag6.M0(2131754480, null), -1, 2, new n9(activity, (byte) 3), hvbVar)).j();
                bw1Var.ab(e97Var);
                bw1Var.cb(e97Var);
                return;
            case 1:
                c41.b0(bw1Var).c(pl.P2(ag6.M0(2131754480, null), -1, 2, new n9(activity, (byte) 2), hvbVar)).j();
                bw1Var.ab(e97Var);
                bw1Var.cb(e97Var);
                return;
            default:
                c41.b0(bw1Var).c(pl.P2(ag6.M0(2131754480, null), -1, 2, new n9(activity, (byte) 4), hvbVar)).j();
                bw1Var.ab(e97Var);
                bw1Var.cb(e97Var);
                return;
        }
    }
}
