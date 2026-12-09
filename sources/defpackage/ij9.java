package defpackage;

import android.app.Activity;
public final class ij9 implements Runnable {
    public final byte a;
    public final kw1 b;
    public final Activity c;
    public final iwb d;
    public final pa7 e;

    public ij9(kw1 kw1Var, Activity activity, iwb iwbVar, pa7 pa7Var, byte b) {
        this.a = b;
        this.b = kw1Var;
        this.c = activity;
        this.d = iwbVar;
        this.e = pa7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pa7 pa7Var = this.e;
        iwb iwbVar = this.d;
        Activity activity = this.c;
        kw1 kw1Var = this.b;
        switch (b) {
            case 0:
                m41.b0(kw1Var).c(bm.Q2(kh6.M0(2131754480, null), -1, 2, new o9(activity, (byte) 3), iwbVar)).j();
                kw1Var.ab(pa7Var);
                kw1Var.cb(pa7Var);
                return;
            case 1:
                m41.b0(kw1Var).c(bm.Q2(kh6.M0(2131754480, null), -1, 2, new o9(activity, (byte) 2), iwbVar)).j();
                kw1Var.ab(pa7Var);
                kw1Var.cb(pa7Var);
                return;
            default:
                m41.b0(kw1Var).c(bm.Q2(kh6.M0(2131754480, null), -1, 2, new o9(activity, (byte) 4), iwbVar)).j();
                kw1Var.ab(pa7Var);
                kw1Var.cb(pa7Var);
                return;
        }
    }
}
