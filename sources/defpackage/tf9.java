package defpackage;

import android.app.Activity;
public final class tf9 implements Runnable {
    public final byte a;
    public final wu1 b;
    public final Activity c;
    public final wue d;
    public final z77 e;

    public tf9(wu1 wu1Var, Activity activity, wue wueVar, z77 z77Var, byte b) {
        this.a = b;
        this.b = wu1Var;
        this.c = activity;
        this.d = wueVar;
        this.e = z77Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        z77 z77Var = this.e;
        wue wueVar = this.d;
        Activity activity = this.c;
        wu1 wu1Var = this.b;
        switch (b) {
            case 0:
                j41.b0(wu1Var).c(pm.S2(rf6.M0(2131754480, null), -1, 2, new p9(activity, (byte) 3), wueVar)).j();
                wu1Var.lb(z77Var);
                wu1Var.nb(z77Var);
                return;
            case 1:
                j41.b0(wu1Var).c(pm.S2(rf6.M0(2131754480, null), -1, 2, new p9(activity, (byte) 2), wueVar)).j();
                wu1Var.lb(z77Var);
                wu1Var.nb(z77Var);
                return;
            default:
                j41.b0(wu1Var).c(pm.S2(rf6.M0(2131754480, null), -1, 2, new p9(activity, (byte) 4), wueVar)).j();
                wu1Var.lb(z77Var);
                wu1Var.nb(z77Var);
                return;
        }
    }
}
