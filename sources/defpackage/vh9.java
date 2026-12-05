package defpackage;

import android.content.Context;
public final class vh9 implements Runnable {
    public final byte a;
    public final Runnable b;
    public final c41 c;
    public final Context d;
    public final hvb e;

    public vh9(Runnable runnable, c41 c41Var, Context context, hvb hvbVar, byte b) {
        this.a = b;
        this.b = runnable;
        this.c = c41Var;
        this.d = context;
        this.e = hvbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hvb hvbVar = this.e;
        Context context = this.d;
        c41 c41Var = this.c;
        Runnable runnable = this.b;
        switch (b) {
            case 0:
                runnable.run();
                c41Var.c(pl.P2(ag6.M0(2131754480, null), -1, 2, new yg1(context, (byte) 10), hvbVar)).j();
                return;
            case 1:
                runnable.run();
                c41Var.c(pl.P2(ag6.M0(2131754480, null), -1, 2, new yg1(context, (byte) 12), hvbVar)).j();
                return;
            default:
                runnable.run();
                c41Var.c(pl.P2(ag6.M0(2131754480, null), -1, 2, new yg1(context, (byte) 13), hvbVar)).j();
                return;
        }
    }
}
