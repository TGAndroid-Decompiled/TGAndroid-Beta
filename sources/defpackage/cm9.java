package defpackage;

import android.app.Activity;
public final class cm9 implements Runnable {
    public final byte a;
    public final zv1 b;
    public final Activity c;
    public final k0c d;
    public final fc7 e;

    public cm9(zv1 zv1Var, Activity activity, k0c k0cVar, fc7 fc7Var, byte b) {
        this.a = b;
        this.b = zv1Var;
        this.c = activity;
        this.d = k0cVar;
        this.e = fc7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fc7 fc7Var = this.e;
        k0c k0cVar = this.d;
        Activity activity = this.c;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                j41.b0(zv1Var).c(bm.R2(wi6.M0(2131754480, null), -1, 2, new p9(activity, (byte) 3), k0cVar)).j();
                zv1Var.Za(fc7Var);
                zv1Var.bb(fc7Var);
                return;
            case 1:
                j41.b0(zv1Var).c(bm.R2(wi6.M0(2131754480, null), -1, 2, new p9(activity, (byte) 2), k0cVar)).j();
                zv1Var.Za(fc7Var);
                zv1Var.bb(fc7Var);
                return;
            default:
                j41.b0(zv1Var).c(bm.R2(wi6.M0(2131754480, null), -1, 2, new p9(activity, (byte) 4), k0cVar)).j();
                zv1Var.Za(fc7Var);
                zv1Var.bb(fc7Var);
                return;
        }
    }
}
