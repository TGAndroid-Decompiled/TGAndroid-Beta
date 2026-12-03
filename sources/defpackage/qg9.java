package defpackage;

import android.content.Context;
public final class qg9 implements Runnable {
    public final byte a;
    public final Runnable b;
    public final c41 c;
    public final Context d;
    public final stb e;

    public qg9(Runnable runnable, c41 c41Var, Context context, stb stbVar, byte b) {
        this.a = b;
        this.b = runnable;
        this.c = c41Var;
        this.d = context;
        this.e = stbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        stb stbVar = this.e;
        Context context = this.d;
        c41 c41Var = this.c;
        Runnable runnable = this.b;
        switch (b) {
            case 0:
                runnable.run();
                c41Var.c(pl.P2(qf6.M0(2131754480, null), -1, 2, new zg1(context, (byte) 10), stbVar)).j();
                return;
            case 1:
                runnable.run();
                c41Var.c(pl.P2(qf6.M0(2131754480, null), -1, 2, new zg1(context, (byte) 12), stbVar)).j();
                return;
            default:
                runnable.run();
                c41Var.c(pl.P2(qf6.M0(2131754480, null), -1, 2, new zg1(context, (byte) 13), stbVar)).j();
                return;
        }
    }
}
