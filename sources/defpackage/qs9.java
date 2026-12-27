package defpackage;

import android.app.Activity;
public final class qs9 implements Runnable {
    public final byte a;
    public final rx1 b;
    public final Activity c;
    public final krd d;
    public final vh7 e;

    public qs9(rx1 rx1Var, Activity activity, krd krdVar, vh7 vh7Var, byte b) {
        this.a = b;
        this.b = rx1Var;
        this.c = activity;
        this.d = krdVar;
        this.e = vh7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vh7 vh7Var = this.e;
        krd krdVar = this.d;
        Activity activity = this.c;
        rx1 rx1Var = this.b;
        switch (b) {
            case 0:
                x51.b0(rx1Var).c(an.S2(qo6.M0(2131754480, null), -1, 2, new p9(activity, (byte) 3), krdVar)).j();
                rx1Var.lb(vh7Var);
                rx1Var.nb(vh7Var);
                return;
            case 1:
                x51.b0(rx1Var).c(an.S2(qo6.M0(2131754480, null), -1, 2, new p9(activity, (byte) 2), krdVar)).j();
                rx1Var.lb(vh7Var);
                rx1Var.nb(vh7Var);
                return;
            default:
                x51.b0(rx1Var).c(an.S2(qo6.M0(2131754480, null), -1, 2, new p9(activity, (byte) 4), krdVar)).j();
                rx1Var.lb(vh7Var);
                rx1Var.nb(vh7Var);
                return;
        }
    }
}
