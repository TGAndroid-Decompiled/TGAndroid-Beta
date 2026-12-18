package defpackage;

import android.app.Activity;
public final class er9 implements Runnable {
    public final byte a;
    public final zw1 b;
    public final Activity c;
    public final f6c d;
    public final ug7 e;

    public er9(zw1 zw1Var, Activity activity, f6c f6cVar, ug7 ug7Var, byte b) {
        this.a = b;
        this.b = zw1Var;
        this.c = activity;
        this.d = f6cVar;
        this.e = ug7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ug7 ug7Var = this.e;
        f6c f6cVar = this.d;
        Activity activity = this.c;
        zw1 zw1Var = this.b;
        switch (b) {
            case 0:
                d51.b0(zw1Var).c(cm.Q2(on6.M0(2131754480, null), -1, 2, new p9(activity, (byte) 3), f6cVar)).j();
                zw1Var.eb(ug7Var);
                zw1Var.gb(ug7Var);
                return;
            case 1:
                d51.b0(zw1Var).c(cm.Q2(on6.M0(2131754480, null), -1, 2, new p9(activity, (byte) 2), f6cVar)).j();
                zw1Var.eb(ug7Var);
                zw1Var.gb(ug7Var);
                return;
            default:
                d51.b0(zw1Var).c(cm.Q2(on6.M0(2131754480, null), -1, 2, new p9(activity, (byte) 4), f6cVar)).j();
                zw1Var.eb(ug7Var);
                zw1Var.gb(ug7Var);
                return;
        }
    }
}
