package defpackage;

import android.app.Activity;
public final class hk9 implements Runnable {
    public final byte a;
    public final gw1 b;
    public final Activity c;
    public final cyb d;
    public final db7 e;

    public hk9(gw1 gw1Var, Activity activity, cyb cybVar, db7 db7Var, byte b) {
        this.a = b;
        this.b = gw1Var;
        this.c = activity;
        this.d = cybVar;
        this.e = db7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        db7 db7Var = this.e;
        cyb cybVar = this.d;
        Activity activity = this.c;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                m41.b0(gw1Var).c(bm.Q2(ki6.M0(2131754480, null), -1, 2, new p9(activity, (byte) 3), cybVar)).j();
                gw1Var.Xa(db7Var);
                gw1Var.Za(db7Var);
                return;
            case 1:
                m41.b0(gw1Var).c(bm.Q2(ki6.M0(2131754480, null), -1, 2, new p9(activity, (byte) 2), cybVar)).j();
                gw1Var.Xa(db7Var);
                gw1Var.Za(db7Var);
                return;
            default:
                m41.b0(gw1Var).c(bm.Q2(ki6.M0(2131754480, null), -1, 2, new p9(activity, (byte) 4), cybVar)).j();
                gw1Var.Xa(db7Var);
                gw1Var.Za(db7Var);
                return;
        }
    }
}
