package defpackage;

import android.app.Activity;
public final class bk9 implements Runnable {
    public final byte a;
    public final gw1 b;
    public final Activity c;
    public final rxb d;
    public final xa7 e;

    public bk9(gw1 gw1Var, Activity activity, rxb rxbVar, xa7 xa7Var, byte b) {
        this.a = b;
        this.b = gw1Var;
        this.c = activity;
        this.d = rxbVar;
        this.e = xa7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xa7 xa7Var = this.e;
        rxb rxbVar = this.d;
        Activity activity = this.c;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                m41.b0(gw1Var).c(bm.Q2(fi6.M0(2131754480, null), -1, 2, new p9(activity, (byte) 3), rxbVar)).j();
                gw1Var.Xa(xa7Var);
                gw1Var.Za(xa7Var);
                return;
            case 1:
                m41.b0(gw1Var).c(bm.Q2(fi6.M0(2131754480, null), -1, 2, new p9(activity, (byte) 2), rxbVar)).j();
                gw1Var.Xa(xa7Var);
                gw1Var.Za(xa7Var);
                return;
            default:
                m41.b0(gw1Var).c(bm.Q2(fi6.M0(2131754480, null), -1, 2, new p9(activity, (byte) 4), rxbVar)).j();
                gw1Var.Xa(xa7Var);
                gw1Var.Za(xa7Var);
                return;
        }
    }
}
