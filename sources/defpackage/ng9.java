package defpackage;

import android.app.Activity;
public final class ng9 implements Runnable {
    public final byte a;
    public final bw1 b;
    public final Activity c;
    public final rtb d;
    public final s87 e;

    public ng9(bw1 bw1Var, Activity activity, rtb rtbVar, s87 s87Var, byte b) {
        this.a = b;
        this.b = bw1Var;
        this.c = activity;
        this.d = rtbVar;
        this.e = s87Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        s87 s87Var = this.e;
        rtb rtbVar = this.d;
        Activity activity = this.c;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                b41.b0(bw1Var).c(ol.O2(of6.M0(2131754480, null), -1, 2, new m9(activity, (byte) 3), rtbVar)).j();
                bw1Var.ab(s87Var);
                bw1Var.cb(s87Var);
                return;
            case 1:
                b41.b0(bw1Var).c(ol.O2(of6.M0(2131754480, null), -1, 2, new m9(activity, (byte) 2), rtbVar)).j();
                bw1Var.ab(s87Var);
                bw1Var.cb(s87Var);
                return;
            default:
                b41.b0(bw1Var).c(ol.O2(of6.M0(2131754480, null), -1, 2, new m9(activity, (byte) 4), rtbVar)).j();
                bw1Var.ab(s87Var);
                bw1Var.cb(s87Var);
                return;
        }
    }
}
