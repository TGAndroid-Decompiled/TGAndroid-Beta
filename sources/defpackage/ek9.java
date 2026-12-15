package defpackage;

import android.app.Activity;
public final class ek9 implements Runnable {
    public final byte a;
    public final gw1 b;
    public final Activity c;
    public final yxb d;
    public final ab7 e;

    public ek9(gw1 gw1Var, Activity activity, yxb yxbVar, ab7 ab7Var, byte b) {
        this.a = b;
        this.b = gw1Var;
        this.c = activity;
        this.d = yxbVar;
        this.e = ab7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ab7 ab7Var = this.e;
        yxb yxbVar = this.d;
        Activity activity = this.c;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                m41.b0(gw1Var).c(bm.Q2(hi6.M0(2131754480, null), -1, 2, new p9(activity, (byte) 3), yxbVar)).j();
                gw1Var.Xa(ab7Var);
                gw1Var.Za(ab7Var);
                return;
            case 1:
                m41.b0(gw1Var).c(bm.Q2(hi6.M0(2131754480, null), -1, 2, new p9(activity, (byte) 2), yxbVar)).j();
                gw1Var.Xa(ab7Var);
                gw1Var.Za(ab7Var);
                return;
            default:
                m41.b0(gw1Var).c(bm.Q2(hi6.M0(2131754480, null), -1, 2, new p9(activity, (byte) 4), yxbVar)).j();
                gw1Var.Xa(ab7Var);
                gw1Var.Za(ab7Var);
                return;
        }
    }
}
