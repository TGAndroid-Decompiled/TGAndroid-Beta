package defpackage;

import android.app.Activity;
public final class ue9 implements Runnable {
    public final byte a;
    public final cv1 b;
    public final Activity c;
    public final trb d;
    public final a77 e;

    public ue9(cv1 cv1Var, Activity activity, trb trbVar, a77 a77Var, byte b) {
        this.a = b;
        this.b = cv1Var;
        this.c = activity;
        this.d = trbVar;
        this.e = a77Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        a77 a77Var = this.e;
        trb trbVar = this.d;
        Activity activity = this.c;
        cv1 cv1Var = this.b;
        switch (b) {
            case 0:
                e31.b0(cv1Var).c(hl.O2(xd6.M0(2131754480, null), -1, 2, new m9(activity, (byte) 3), trbVar)).j();
                cv1Var.Za(a77Var);
                cv1Var.bb(a77Var);
                return;
            case 1:
                e31.b0(cv1Var).c(hl.O2(xd6.M0(2131754480, null), -1, 2, new m9(activity, (byte) 2), trbVar)).j();
                cv1Var.Za(a77Var);
                cv1Var.bb(a77Var);
                return;
            default:
                e31.b0(cv1Var).c(hl.O2(xd6.M0(2131754480, null), -1, 2, new m9(activity, (byte) 4), trbVar)).j();
                cv1Var.Za(a77Var);
                cv1Var.bb(a77Var);
                return;
        }
    }
}
