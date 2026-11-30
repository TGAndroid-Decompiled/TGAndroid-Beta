package defpackage;

import android.app.Activity;
public final class md9 implements Runnable {
    public final byte a;
    public final cv1 b;
    public final Activity c;
    public final kqb d;
    public final y57 e;

    public md9(cv1 cv1Var, Activity activity, kqb kqbVar, y57 y57Var, byte b) {
        this.a = b;
        this.b = cv1Var;
        this.c = activity;
        this.d = kqbVar;
        this.e = y57Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y57 y57Var = this.e;
        kqb kqbVar = this.d;
        Activity activity = this.c;
        cv1 cv1Var = this.b;
        switch (b) {
            case 0:
                e31.b0(cv1Var).c(gl.O2(sc6.M0(2131754480, null), -1, 2, new m9(activity, (byte) 3), kqbVar)).j();
                cv1Var.Za(y57Var);
                cv1Var.bb(y57Var);
                return;
            case 1:
                e31.b0(cv1Var).c(gl.O2(sc6.M0(2131754480, null), -1, 2, new m9(activity, (byte) 2), kqbVar)).j();
                cv1Var.Za(y57Var);
                cv1Var.bb(y57Var);
                return;
            default:
                e31.b0(cv1Var).c(gl.O2(sc6.M0(2131754480, null), -1, 2, new m9(activity, (byte) 4), kqbVar)).j();
                cv1Var.Za(y57Var);
                cv1Var.bb(y57Var);
                return;
        }
    }
}
