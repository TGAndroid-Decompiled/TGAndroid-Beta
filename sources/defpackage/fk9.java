package defpackage;

import android.app.Activity;
public final class fk9 implements Runnable {
    public final byte a;
    public final gw1 b;
    public final Activity c;
    public final ayb d;
    public final bb7 e;

    public fk9(gw1 gw1Var, Activity activity, ayb aybVar, bb7 bb7Var, byte b) {
        this.a = b;
        this.b = gw1Var;
        this.c = activity;
        this.d = aybVar;
        this.e = bb7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bb7 bb7Var = this.e;
        ayb aybVar = this.d;
        Activity activity = this.c;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                m41.b0(gw1Var).c(bm.Q2(ii6.M0(2131754480, null), -1, 2, new p9(activity, (byte) 3), aybVar)).j();
                gw1Var.Xa(bb7Var);
                gw1Var.Za(bb7Var);
                return;
            case 1:
                m41.b0(gw1Var).c(bm.Q2(ii6.M0(2131754480, null), -1, 2, new p9(activity, (byte) 2), aybVar)).j();
                gw1Var.Xa(bb7Var);
                gw1Var.Za(bb7Var);
                return;
            default:
                m41.b0(gw1Var).c(bm.Q2(ii6.M0(2131754480, null), -1, 2, new p9(activity, (byte) 4), aybVar)).j();
                gw1Var.Xa(bb7Var);
                gw1Var.Za(bb7Var);
                return;
        }
    }
}
