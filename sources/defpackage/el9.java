package defpackage;

import android.app.Activity;
public final class el9 implements Runnable {
    public final byte a;
    public final yv1 b;
    public final Activity c;
    public final ule d;
    public final dc7 e;

    public el9(yv1 yv1Var, Activity activity, ule uleVar, dc7 dc7Var, byte b) {
        this.a = b;
        this.b = yv1Var;
        this.c = activity;
        this.d = uleVar;
        this.e = dc7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dc7 dc7Var = this.e;
        ule uleVar = this.d;
        Activity activity = this.c;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                v41.b0(yv1Var).c(nm.S2(fj6.M0(2131754480, null), -1, 2, new n9(activity, (byte) 3), uleVar)).j();
                yv1Var.lb(dc7Var);
                yv1Var.nb(dc7Var);
                return;
            case 1:
                v41.b0(yv1Var).c(nm.S2(fj6.M0(2131754480, null), -1, 2, new n9(activity, (byte) 2), uleVar)).j();
                yv1Var.lb(dc7Var);
                yv1Var.nb(dc7Var);
                return;
            default:
                v41.b0(yv1Var).c(nm.S2(fj6.M0(2131754480, null), -1, 2, new n9(activity, (byte) 4), uleVar)).j();
                yv1Var.lb(dc7Var);
                yv1Var.nb(dc7Var);
                return;
        }
    }
}
