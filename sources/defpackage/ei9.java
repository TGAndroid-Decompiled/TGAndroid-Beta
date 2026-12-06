package defpackage;

import android.app.Activity;
public final class ei9 implements Runnable {
    public final byte a;
    public final gw1 b;
    public final Activity c;
    public final nvb d;
    public final k97 e;

    public ei9(gw1 gw1Var, Activity activity, nvb nvbVar, k97 k97Var, byte b) {
        this.a = b;
        this.b = gw1Var;
        this.c = activity;
        this.d = nvbVar;
        this.e = k97Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        k97 k97Var = this.e;
        nvb nvbVar = this.d;
        Activity activity = this.c;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                h41.b0(gw1Var).c(ul.P2(fg6.M0(2131754480, null), -1, 2, new o9(activity, (byte) 3), nvbVar)).j();
                gw1Var.ab(k97Var);
                gw1Var.cb(k97Var);
                return;
            case 1:
                h41.b0(gw1Var).c(ul.P2(fg6.M0(2131754480, null), -1, 2, new o9(activity, (byte) 2), nvbVar)).j();
                gw1Var.ab(k97Var);
                gw1Var.cb(k97Var);
                return;
            default:
                h41.b0(gw1Var).c(ul.P2(fg6.M0(2131754480, null), -1, 2, new o9(activity, (byte) 4), nvbVar)).j();
                gw1Var.ab(k97Var);
                gw1Var.cb(k97Var);
                return;
        }
    }
}
