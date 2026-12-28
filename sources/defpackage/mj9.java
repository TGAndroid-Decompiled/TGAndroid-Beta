package defpackage;

import android.app.Activity;
public final class mj9 implements Runnable {
    public final byte a;
    public final yv1 b;
    public final Activity c;
    public final wie d;
    public final xa7 e;

    public mj9(yv1 yv1Var, Activity activity, wie wieVar, xa7 xa7Var, byte b) {
        this.a = b;
        this.b = yv1Var;
        this.c = activity;
        this.d = wieVar;
        this.e = xa7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xa7 xa7Var = this.e;
        wie wieVar = this.d;
        Activity activity = this.c;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                u41.b0(yv1Var).c(nm.S2(ki6.M0(2131754480, null), -1, 2, new n9(activity, (byte) 3), wieVar)).j();
                yv1Var.lb(xa7Var);
                yv1Var.nb(xa7Var);
                return;
            case 1:
                u41.b0(yv1Var).c(nm.S2(ki6.M0(2131754480, null), -1, 2, new n9(activity, (byte) 2), wieVar)).j();
                yv1Var.lb(xa7Var);
                yv1Var.nb(xa7Var);
                return;
            default:
                u41.b0(yv1Var).c(nm.S2(ki6.M0(2131754480, null), -1, 2, new n9(activity, (byte) 4), wieVar)).j();
                yv1Var.lb(xa7Var);
                yv1Var.nb(xa7Var);
                return;
        }
    }
}
