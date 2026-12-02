package defpackage;

import android.app.Activity;
public final class og9 implements Runnable {
    public final byte a;
    public final bw1 b;
    public final Activity c;
    public final stb d;
    public final t87 e;

    public og9(bw1 bw1Var, Activity activity, stb stbVar, t87 t87Var, byte b) {
        this.a = b;
        this.b = bw1Var;
        this.c = activity;
        this.d = stbVar;
        this.e = t87Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t87 t87Var = this.e;
        stb stbVar = this.d;
        Activity activity = this.c;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                b41.b0(bw1Var).c(ol.O2(pf6.M0(2131754480, null), -1, 2, new m9(activity, (byte) 3), stbVar)).j();
                bw1Var.ab(t87Var);
                bw1Var.cb(t87Var);
                return;
            case 1:
                b41.b0(bw1Var).c(ol.O2(pf6.M0(2131754480, null), -1, 2, new m9(activity, (byte) 2), stbVar)).j();
                bw1Var.ab(t87Var);
                bw1Var.cb(t87Var);
                return;
            default:
                b41.b0(bw1Var).c(ol.O2(pf6.M0(2131754480, null), -1, 2, new m9(activity, (byte) 4), stbVar)).j();
                bw1Var.ab(t87Var);
                bw1Var.cb(t87Var);
                return;
        }
    }
}
